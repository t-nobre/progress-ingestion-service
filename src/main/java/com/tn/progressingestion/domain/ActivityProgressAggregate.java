package com.tn.progressingestion.domain;

import lombok.Data;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Data
public class ActivityProgressAggregate {

    private BigDecimal planned = BigDecimal.ZERO;
    private BigDecimal executed = BigDecimal.ZERO;

    private static final int SCALE = 2;
    private static final RoundingMode ROUNDING = RoundingMode.HALF_UP;

    public void addPlanned(BigDecimal value) {
        if (value != null) {
            planned = planned.add(value)
                    .setScale(SCALE, ROUNDING);
        }
    }

    public void addExecuted(BigDecimal value) {
        if (value != null) {
            executed = executed.add(value)
                    .setScale(SCALE, ROUNDING);
        }
    }

}