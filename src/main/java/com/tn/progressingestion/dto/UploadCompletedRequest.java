package com.tn.progressingestion.dto;

import com.tn.progressingestion.domain.UploadType;
import lombok.Data;

import java.time.LocalDate;
import java.util.UUID;

@Data
public class UploadCompletedRequest {

    private LocalDate referenceDate;

    private UUID uploadId;

    private UploadType type;

}