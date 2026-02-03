package com.tn.progressingestion.service;

import com.tn.progressingestion.dto.CreateUploadJobRequest;
import com.tn.progressingestion.dto.UploadJobResponse;
import com.tn.progressingestion.entity.UploadJob;
import com.tn.progressingestion.repository.UploadJobRepository;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class UploadJobService {

    private final UploadJobRepository repository;

    public UploadJobService(UploadJobRepository repository) {
        this.repository = repository;
    }

    public UploadJobResponse createJob(CreateUploadJobRequest request) {
        UploadJob job = new UploadJob(
                UUID.randomUUID(),
                request.getReferenceDate()
        );

        repository.save(job);

        return new UploadJobResponse(
                job.getUploadId(),
                job.getReferenceDate()
        );
    }
}
