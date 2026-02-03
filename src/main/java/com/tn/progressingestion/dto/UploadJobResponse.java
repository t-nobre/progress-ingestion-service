package com.tn.progressingestion.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;
import java.util.UUID;

@Data
@AllArgsConstructor
public class UploadJobResponse {

    private UUID uploadId;

    private LocalDate referenceDate;

}
