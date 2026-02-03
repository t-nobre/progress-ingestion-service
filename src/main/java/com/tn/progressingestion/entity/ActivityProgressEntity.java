package com.tn.progressingestion.entity;

import com.tn.progressingestion.domain.ActivityType;
import com.tn.progressingestion.domain.Unit;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(
    name = "activity_progress",
    uniqueConstraints = @UniqueConstraint(
        columnNames = {
            "reference_date",
            "activity",
            "activity_type",
            "unit"
        }
    )
)
public class ActivityProgressEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate referenceDate;

    private String activity;

    @Enumerated(EnumType.STRING)
    private ActivityType activityType;

    @Enumerated(EnumType.STRING)
    private Unit unit;

    private BigDecimal plannedAmount;
    private BigDecimal executedAmount;
}
