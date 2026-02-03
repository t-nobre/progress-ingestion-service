package com.tn.progressingestion.domain;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class ActivityProgressAggregate {

    private BigDecimal planned = BigDecimal.ZERO;
    private BigDecimal executed = BigDecimal.ZERO;

    public void addPlanned(BigDecimal value) {
        planned = planned.add(value);
    }

    public void addExecuted(BigDecimal value) {
        executed = executed.add(value);
    }

}