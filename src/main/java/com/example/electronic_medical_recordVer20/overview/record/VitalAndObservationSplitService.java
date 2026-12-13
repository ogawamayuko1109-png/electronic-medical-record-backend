package com.example.electronic_medical_recordVer20.overview.record;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Collections;

//バイタルと観察項目を分けるサービス⇒バイタル用のサービス、観察用のサービスにつなぐ
@Service
public class VitalAndObservationSplitService {

    private final VitalRecordService vitalRecordService;
    private final ObservationRecordService observationRecordService;

    public VitalAndObservationSplitService(
            VitalRecordService vitalRecordService,
            ObservationRecordService observationRecordService) {
        this.vitalRecordService = vitalRecordService;
        this.observationRecordService = observationRecordService;
    }

    @Transactional
    public BatchRecordResponse createBatchRecord(Long patientId, BatchRecordRequest request) {  
        VitalRecord vital = new VitalRecord();
        vital.setPatientId(patientId);
        vital.setRecordedAt(request.recordedAt());
        vital.setBodyTemperature(request.bodyTemperature());
        vital.setPulseRate(request.pulseRate());
        vital.setRespiratoryRate(request.respiratoryRate());
        vital.setBloodPressureHigh(request.bloodPressureHigh());
        vital.setBloodPressureLow(request.bloodPressureLow());
        vital.setSpO2(request.spO2());

        VitalRecord savedVital = vitalRecordService.saveVital(vital);
        List<VitalRecord> savedVitals = (savedVital != null)
                ? List.of(savedVital)
                : Collections.emptyList();

        List<ObservationRecord> savedObservations = observationRecordService.saveBulkObservations(
                patientId,
                request.recordedAt(),
                request.observationItems()
        );

        return new BatchRecordResponse(savedVitals, savedObservations);
    } 

    public BatchRecordResponse getBatchRecord(Long patientId, LocalDate startDate, LocalDate endDate) {
        if (patientId == null || startDate == null || endDate == null || startDate.isAfter(endDate)) {
            return new BatchRecordResponse(null, Collections.emptyList());
        }

        // 最大7日分（開始日〜開始日+6日）に制限
        long daysBetween = ChronoUnit.DAYS.between(startDate, endDate);
        LocalDate adjustedEndDate = (daysBetween >= 7) ? startDate.plusDays(6) : endDate;

        LocalDateTime startAt = startDate.atStartOfDay();
        LocalDateTime endAt = adjustedEndDate.atTime(LocalTime.MAX);

        // 観察項目：各日・各項目ごとの最新を取得
        List<ObservationRecord> observations =
                observationRecordService.getObservationsInPeriod(patientId, startAt, endAt);

        // バイタル:全件の取得
        List<VitalRecord> vitals =
                vitalRecordService.getVitalsInPeriod(patientId, startAt, endAt);
        
        return new BatchRecordResponse(vitals, observations);
    }
}


