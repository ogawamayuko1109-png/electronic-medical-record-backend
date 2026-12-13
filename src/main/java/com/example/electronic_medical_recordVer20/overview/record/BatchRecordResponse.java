package com.example.electronic_medical_recordVer20.overview.record;

import java.util.List;

//response用DTO
        public record BatchRecordResponse(
        List<VitalRecord> vitals,
        List<ObservationRecord> observations
) {}