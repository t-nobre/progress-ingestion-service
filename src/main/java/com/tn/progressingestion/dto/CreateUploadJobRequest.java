package com.tn.progressingestion.dto;

import java.time.LocalDate;

public class CreateUploadJobRequest {

    private LocalDate referenceDate;

    public LocalDate getReferenceDate() {
        return referenceDate;
    }

    public void setReferenceDate(LocalDate referenceDate) {
        this.referenceDate = referenceDate;
    }
}
