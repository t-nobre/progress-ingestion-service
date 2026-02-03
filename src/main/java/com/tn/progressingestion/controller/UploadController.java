package com.tn.progressingestion.controller;

import com.tn.progressingestion.domain.UploadType;
import com.tn.progressingestion.dto.PresignedUrlResponse;
import com.tn.progressingestion.dto.UploadCompletedRequest;
import com.tn.progressingestion.service.UploadService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/progress/jobs")
@RequiredArgsConstructor
public class UploadController {

    private final UploadService uploadService;

    @PostMapping("/{uploadId}/upload-url")
    public PresignedUrlResponse generateUploadUrl(
            @PathVariable UUID uploadId,
            @RequestParam UploadType type
    ) {
        return uploadService.generatePresignedUrl(uploadId, type);
    }


    @PostMapping("/{uploadId}/completed")
    public ResponseEntity<Void> completed(
            @PathVariable UUID uploadId,
            @RequestParam UploadType type
    ) {
        uploadService.markCompleted(uploadId, type);
        return ResponseEntity.ok().build();
    }

}