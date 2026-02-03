package com.tn.progressingestion.parser;

import com.tn.progressingestion.domain.ActivityType;
import com.tn.progressingestion.domain.Unit;
import com.tn.progressingestion.domain.UploadType;
import com.tn.progressingestion.dto.ActivityProgressDTO;
import org.springframework.stereotype.Component;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.stream.Stream;

@Component
public class ActivityProgressCsvParser {

    public Stream<ActivityProgressDTO> parse(
            InputStream inputStream,
            UploadType type
    ) {

        BufferedReader reader =
                new BufferedReader(new InputStreamReader(inputStream));

        return reader.lines()
                .skip(1) // header
                .filter(line -> !line.isBlank())
                .map(line -> toDto(line, type));
    }

    private ActivityProgressDTO toDto(String line, UploadType type) {

        String[] parts = line.split(",");

        ActivityProgressDTO dto = ActivityProgressDTO.builder().build();
        dto.setActivityDate(LocalDate.parse(parts[0]));
        dto.setActivity(parts[1]);
        dto.setActivityType(ActivityType.valueOf(parts[2].toUpperCase()));
        dto.setUnit(Unit.valueOf(parts[3].toUpperCase()));

        BigDecimal amount = new BigDecimal(parts[4]);

        if (type == UploadType.PLANNED) {
            dto.setPlannedAmount(amount);
        } else {
            dto.setExecutedAmount(amount);
        }

        return dto;
    }

}
