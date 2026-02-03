package com.tn.progressingestion.dto;

import com.tn.progressingestion.domain.UploadType;
import lombok.Data;

import java.time.LocalDate;

@Data
public class UploadRequest {

    private LocalDate referenceDate;

    private UploadType uploadType;

    private String uploadId;

}