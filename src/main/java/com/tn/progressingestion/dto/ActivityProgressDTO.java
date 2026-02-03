package com.tn.progressingestion.dto;

import com.tn.progressingestion.domain.ActivityType;
import com.tn.progressingestion.domain.Unit;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@Builder
public class ActivityProgressDTO {

    private LocalDate activityDate;
    private String activity;
    private ActivityType activityType;
    private Unit unit;
    private BigDecimal plannedAmount;
    private BigDecimal executedAmount;

}