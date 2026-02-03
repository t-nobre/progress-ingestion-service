package com.tn.progressingestion.domain;

import java.time.LocalDate;

public record ActivityProgressKey(
        LocalDate referenceDate,
        String activity,
        ActivityType activityType,
        Unit unit
) {
}