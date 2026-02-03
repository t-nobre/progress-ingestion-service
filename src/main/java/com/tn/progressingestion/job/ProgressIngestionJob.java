package com.tn.progressingestion.job;

import com.tn.progressingestion.aggregation.ProgressAggregator;
import com.tn.progressingestion.domain.UploadType;
import com.tn.progressingestion.entity.UploadJob;
import com.tn.progressingestion.parser.ActivityProgressCsvParser;
import com.tn.progressingestion.persistence.ActivityProgressJdbcPersistence;
import com.tn.progressingestion.storage.FileStorage;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.io.InputStream;

@Component
@Slf4j
@RequiredArgsConstructor
public class ProgressIngestionJob {

    private static final Integer BATCH_SIZE = 1000;

    private final ActivityProgressCsvParser parser;

    private final ProgressAggregator aggregator;

    private final ActivityProgressJdbcPersistence persistence;

    private final FileStorage fileStorage;

    public void run(UploadJob uploadJob) {

        log.info("Starting ingestion job {}", uploadJob.getUploadId());

        InputStream plannedStream = fileStorage.getPlanned(uploadJob);
        InputStream executedStream = fileStorage.getExecuted(uploadJob);

        parseAndProcess(plannedStream, UploadType.PLANNED);
        parseAndProcess(executedStream, UploadType.EXECUTED);

        flushRemaining();
    }

    private void parseAndProcess(InputStream inputStream, UploadType type) {
        parser.parse(inputStream, type)
                .forEach(dto -> {
                    aggregator.add(dto);

                    if (aggregator.size() >= BATCH_SIZE) {
                        persistence.upsert(aggregator.snapshot());
                        aggregator.clear();
                    }
                });
    }

    private void flushRemaining() {
        if (aggregator.size() > 0) {
            persistence.upsert(aggregator.snapshot());
            aggregator.clear();
        }
    }

}