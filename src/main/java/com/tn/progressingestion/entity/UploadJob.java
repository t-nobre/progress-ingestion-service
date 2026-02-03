package com.tn.progressingestion.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "upload_job")
@Data
public class UploadJob {

    @Id
    @GeneratedValue
    private Long id;

    @Column(nullable = false, unique = true)
    private UUID uploadId;

    @Column(nullable = false)
    private LocalDate referenceDate;

    private boolean plannedReceived;
    private boolean executedReceived;
    private boolean ready;

    protected UploadJob() {}

    public UploadJob(UUID uploadId, LocalDate referenceDate) {
        this.uploadId = uploadId;
        this.referenceDate = referenceDate;
        this.plannedReceived = false;
        this.executedReceived = false;
        this.ready = false;
    }

    public void markPlannedReceived() {
        this.plannedReceived = true;
    }

    public void markExecutedReceived() {
        this.executedReceived = true;
    }

    public boolean isReadyToRun() {
        return plannedReceived && executedReceived && !ready;
    }

    public void markReady() {
        this.ready = true;
    }
}
