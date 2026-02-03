package com.tn.progressingestion.view;

import com.tn.progressingestion.domain.ActivityType;
import com.tn.progressingestion.domain.Unit;

import java.math.BigDecimal;
import java.time.LocalDate;

public record ActivityProgressRow(
        LocalDate date,
        ActivityType type,
        String activity,
        Unit unit,
        BigDecimal planned,
        BigDecimal executed
) {}
