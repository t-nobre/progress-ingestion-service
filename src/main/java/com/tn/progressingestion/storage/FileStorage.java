package com.tn.progressingestion.storage;

import com.tn.progressingestion.entity.UploadJob;

import java.io.InputStream;

public interface FileStorage {

    InputStream getPlanned(UploadJob job);

    InputStream getExecuted(UploadJob job);
}
