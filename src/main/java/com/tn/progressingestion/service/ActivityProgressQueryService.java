package com.tn.progressingestion.service;

import com.tn.progressingestion.domain.ActivityType;
import com.tn.progressingestion.domain.Unit;
import com.tn.progressingestion.view.ActivityProgressRow;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ActivityProgressQueryService {

    private final NamedParameterJdbcTemplate jdbc;

    public List<String> findActivities() {
        return jdbc.getJdbcTemplate().queryForList(
                "select distinct activity from activity_progress order by activity",
                String.class
        );
    }

    public List<ActivityProgressRow> find(
            LocalDate date,
            String activity,
            String type
    ) {
        StringBuilder sql = new StringBuilder("""
        select
            reference_date,
            activity_type,
            activity,
            unit,
            planned_amount,
            executed_amount
        from activity_progress
        where 1=1
    """);

        MapSqlParameterSource params = new MapSqlParameterSource();

        if (date != null) {
            sql.append(" and reference_date = :date");
            params.addValue("date", date);
        }

        if (activity != null && !activity.isBlank()) {
            sql.append(" and activity = :activity");
            params.addValue("activity", activity);
        }

        if (type != null && !type.isBlank()) {
            sql.append(" and activity_type = :type");
            params.addValue("type", type);
        }

        sql.append(" order by reference_date, activity_type, activity");

        return jdbc.query(
                sql.toString(),
                params,
                rowMapper()
        );
    }

    private RowMapper<ActivityProgressRow> rowMapper() {
        return (rs, rowNum) -> new ActivityProgressRow(
                rs.getDate("reference_date").toLocalDate(),
                ActivityType.valueOf(rs.getString("activity_type")),
                rs.getString("activity"),
                Unit.valueOf(rs.getString("unit")),
                rs.getBigDecimal("planned_amount"),
                rs.getBigDecimal("executed_amount")
        );
    }

}