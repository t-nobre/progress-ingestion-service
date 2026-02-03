package com.tn.progressingestion.controller;

import com.tn.progressingestion.dto.CreateUploadJobRequest;
import com.tn.progressingestion.dto.UploadJobResponse;
import com.tn.progressingestion.service.UploadJobService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/progress/jobs")
public class UploadJobController {

    private final UploadJobService uploadJobService;

    public UploadJobController(UploadJobService uploadJobService) {
        this.uploadJobService = uploadJobService;
    }

    @PostMapping
    public UploadJobResponse createJob(@RequestBody CreateUploadJobRequest request) {
        return uploadJobService.createJob(request);
    }
}
