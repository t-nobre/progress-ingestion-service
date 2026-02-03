package com.tn.progressingestion.storage;

import com.tn.progressingestion.entity.UploadJob;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.GetObjectRequest;

import java.io.InputStream;

@Component
@RequiredArgsConstructor
public class S3FileStorage implements FileStorage {

    private final S3Client s3Client;

    @Value("${app.s3.bucket}")
    private String bucketName;

    @Override
    public InputStream getPlanned(UploadJob job) {
        return getObject(job, "planned.csv");
    }

    @Override
    public InputStream getExecuted(UploadJob job) {
        return getObject(job, "executed.csv");
    }

    private InputStream getObject(UploadJob job, String fileName) {

        String key = String.format(
                "progress/%s/%s/%s",
                job.getReferenceDate(),
                job.getUploadId(),
                fileName
        );

        GetObjectRequest request = GetObjectRequest.builder()
                .bucket(bucketName)
                .key(key)
                .build();

        return s3Client.getObject(request);
    }
}
