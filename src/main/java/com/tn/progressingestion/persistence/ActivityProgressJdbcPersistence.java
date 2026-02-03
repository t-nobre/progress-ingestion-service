package com.tn.progressingestion.persistence;

import com.tn.progressingestion.domain.ActivityProgressAggregate;
import com.tn.progressingestion.domain.ActivityProgressKey;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;


@Slf4j
@Component
@RequiredArgsConstructor
public class ActivityProgressJdbcPersistence implements ActivityProgressPersistence {

    private final NamedParameterJdbcTemplate jdbcTemplate;

    private static final String SQL = """
INSERT INTO activity_progress
(reference_date, activity, activity_type, unit, planned_amount, executed_amount)
VALUES
(:referenceDate, :activity, :activityType, :unit, :planned, :executed)
ON CONFLICT (reference_date, activity, activity_type, unit)
DO UPDATE SET
planned_amount  = activity_progress.planned_amount  + EXCLUDED.planned_amount,
executed_amount = activity_progress.executed_amount + EXCLUDED.executed_amount
""";

    @Override
    @Transactional
    public void upsert(Map<ActivityProgressKey, ActivityProgressAggregate> snapshot) {
        log.info("Upserting activity progress aggregate {}", snapshot.size());

        if (snapshot.isEmpty()) {
            return;
        }

        List<MapSqlParameterSource> batch = snapshot.entrySet().stream().map(this::toParams).toList();

        jdbcTemplate.batchUpdate(SQL, batch.toArray(new SqlParameterSource[0]));
    }

    private MapSqlParameterSource toParams(
            Map.Entry<ActivityProgressKey, ActivityProgressAggregate> entry
    ) {
        ActivityProgressKey key = entry.getKey();
        ActivityProgressAggregate agg = entry.getValue();

        return new MapSqlParameterSource()
                .addValue("referenceDate", key.referenceDate())
                .addValue("activity", key.activity())
                .addValue("activityType", key.activityType().name())
                .addValue("unit", key.unit().name())
                .addValue("planned", agg.getPlanned())
                .addValue("executed", agg.getExecuted());
    }

}
