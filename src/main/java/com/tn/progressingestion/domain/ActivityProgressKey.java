package com.tn.progressingestion.domain;

import java.time.LocalDate;

public record ActivityProgressKey(
        LocalDate activityDate,
        String activity,
        ActivityType activityType,
        Unit unit
) {
}