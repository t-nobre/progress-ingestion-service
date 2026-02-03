package com.tn.progressingestion.service;

import com.tn.progressingestion.domain.UploadType;
import com.tn.progressingestion.dto.PresignedUrlResponse;
import com.tn.progressingestion.entity.UploadJob;
import com.tn.progressingestion.job.ProgressIngestionJob;
import com.tn.progressingestion.repository.UploadJobRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;
import software.amazon.awssdk.services.s3.presigner.S3Presigner;
import software.amazon.awssdk.services.s3.presigner.model.PutObjectPresignRequest;

import java.time.Duration;
import java.time.LocalDate;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UploadService {

    private final S3Presigner s3Presigner;

    private final UploadJobRepository uploadJobRepository;

    private final ProgressIngestionJob ingestionJob;

    @Value("${app.s3.bucket}")
    private String bucketName;

    public PresignedUrlResponse generatePresignedUrl(UUID uploadId, UploadType type) {

        UploadJob job = uploadJobRepository.findByUploadId(uploadId)
                .orElseThrow(() -> new IllegalArgumentException("UploadJob not found"));

        String key = buildKey(
                job.getReferenceDate(),
                job.getUploadId(),
                type
        );

        String presignedUrl = generatePutUrl(key);

        return new PresignedUrlResponse(presignedUrl);
    }

    @Transactional
    public void markCompleted(UUID uploadId, UploadType type) {

        UploadJob job = uploadJobRepository.findByUploadId(uploadId)
                .orElseThrow(() -> new IllegalArgumentException("UploadJob not found"));

        if (type == UploadType.PLANNED) {
            job.markPlannedReceived();
        }

        if (type == UploadType.EXECUTED) {
            job.markExecutedReceived();
        }

        if (job.isReadyToRun()) {
            job.markReady();
            ingestionJob.run(job);
        }

        uploadJobRepository.save(job);
    }

    private String buildKey(
            LocalDate referenceDate,
            UUID uploadId,
            UploadType type
    ) {
        return String.format(
                "progress/%s/%s/%s.csv",
                referenceDate,
                uploadId,
                type.name().toLowerCase()
        );
    }

    private String generatePutUrl(String key) {

        PutObjectRequest objectRequest = PutObjectRequest.builder()
                .bucket(bucketName)
                .key(key)
                .contentType("text/csv")
                .build();

        PutObjectPresignRequest presignRequest =
                PutObjectPresignRequest.builder()
                        .signatureDuration(Duration.ofMinutes(15))
                        .putObjectRequest(objectRequest)
                        .build();

        return s3Presigner
                .presignPutObject(presignRequest)
                .url()
                .toString();
    }


}