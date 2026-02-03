package com.tn.progressingestion.persistence;

import com.tn.progressingestion.domain.ActivityProgressAggregate;
import com.tn.progressingestion.domain.ActivityProgressKey;

import java.util.Map;

public interface ActivityProgressPersistence {

    void upsert(Map<ActivityProgressKey, ActivityProgressAggregate> snapshot);

}
