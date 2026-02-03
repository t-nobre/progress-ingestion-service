package com.tn.progressingestion.persistence;

import com.tn.progressingestion.domain.ActivityProgressAggregate;
import com.tn.progressingestion.domain.ActivityProgressKey;
import lombok.extern.slf4j.Slf4j;
import org.springframework.transaction.annotation.Transactional;

import java.util.Map;


@Slf4j
public class ActivityProgressPersistence {

    @Transactional
    public void upsert(Map<ActivityProgressKey, ActivityProgressAggregate> snapshot) {
        log.info("Upserting activity progress aggregate {}", snapshot.size());
    }

}
