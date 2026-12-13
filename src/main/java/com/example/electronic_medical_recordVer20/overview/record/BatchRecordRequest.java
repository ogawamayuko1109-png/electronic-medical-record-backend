package com.example.electronic_medical_recordVer20.overview.record;

import java.time.LocalDateTime;
import java.util.List;

//フロントから受け取る用のDTO
public record BatchRecordRequest(
        Long patientId,
        LocalDateTime recordedAt,
        Double bodyTemperature,
        Integer pulseRate,
        Integer respiratoryRate,
        Integer bloodPressureHigh,
        Integer bloodPressureLow,
        Integer spO2,
        List<ObservationRecord> observationItems
) {}