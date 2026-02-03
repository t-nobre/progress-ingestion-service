package com.tn.progressingestion.aggregation;

import com.tn.progressingestion.domain.ActivityProgressAggregate;
import com.tn.progressingestion.domain.ActivityProgressKey;
import com.tn.progressingestion.dto.ActivityProgressDTO;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Component
public class ProgressAggregator {

    Map<ActivityProgressKey, ActivityProgressAggregate> snapshot = new  HashMap<>();

    public void add(ActivityProgressDTO dto) {
        ActivityProgressKey key = new ActivityProgressKey(
                dto.getActivityDate(),
                dto.getActivity(),
                dto.getActivityType(),
                dto.getUnit()
        );

        ActivityProgressAggregate agg =
                snapshot.computeIfAbsent(key, k -> new ActivityProgressAggregate());

        agg.addPlanned(dto.getPlannedAmount());
        agg.addExecuted(dto.getExecutedAmount());

    }

    public int size() {
        return snapshot().size();
    }

    public Map<ActivityProgressKey, ActivityProgressAggregate> snapshot() {
        return snapshot;
    }

    public void clear() {
        snapshot = new HashMap<>();
    }

}