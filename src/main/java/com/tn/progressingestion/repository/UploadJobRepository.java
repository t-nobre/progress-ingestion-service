package com.tn.progressingestion.repository;

import com.tn.progressingestion.entity.UploadJob;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface UploadJobRepository extends JpaRepository<UploadJob, UUID> {

    Optional<UploadJob> findByUploadId(UUID uploadId);
}
