package com.example.electronic_medical_recordVer20.overview.record;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

// バイタルの基準値判定を行う。⇒バイタルリポジトリにバイタルエンティティへの保存を指示
@Service
public class VitalRecordService {

    private static final String DOCTOR_CALL_LINE_ALERT = "ドクターコールラインを超えました";

    public record VitalSaveResult(VitalRecord record, List<String> alerts) {}

    private final VitalRecordRepository vitalRepository;

    public VitalRecordService(VitalRecordRepository vitalRepository) {
        this.vitalRepository = vitalRepository;
    }

    // バイタル指定期間内の全件取得
    public List<VitalRecord> getVitalsInPeriod(
            Long patientId,
            LocalDateTime startAt,
            LocalDateTime endAt) {
        List<VitalRecord> result = new ArrayList<>();
        if (patientId == null || startAt == null || endAt == null || startAt.isAfter(endAt)) {
            return result;
        }

        List<VitalRecord> rawRecords =
                vitalRepository.findByPatientIdAndRecordedAtBetweenOrderByRecordedAtDescIdDesc(
                        patientId,
                        startAt,
                        endAt
                );
        return rawRecords != null ? rawRecords : result;
    }

    // 既存互換：DBへ保存（VitalRecordのみ返す）
    @Transactional
    public VitalRecord saveVital(VitalRecord request) {
        return saveVitalWithAlerts(request).record();
    }

    // DBへ保存し、ドクターコールライン超過の有無に応じたアラートも返す
    @Transactional
    public VitalSaveResult saveVitalWithAlerts(VitalRecord request) {
        if (request.getRecordedAt() == null) {
            request.setRecordedAt(LocalDateTime.now());
        }

        boolean violated = hasDoctorCallLineViolation(request);
        List<String> alerts = violated
                ? List.of(DOCTOR_CALL_LINE_ALERT)
                : Collections.emptyList();

        if (!alerts.isEmpty()) {
            System.out.println("バイタル逸脱アラート: " + alerts);
        }

        VitalRecord saved = vitalRepository.save(request);
        return new VitalSaveResult(saved, alerts);
    }

    // バイタルの6項目だけを取り出してコールライン超過チェック（観察項目リストはここを通さない）
    private boolean hasDoctorCallLineViolation(VitalRecord request) {
        Double temp = request.getBodyTemperature();
        Integer pulse = request.getPulseRate();
        Integer resp = request.getRespiratoryRate();
        Integer bpHigh = request.getBloodPressureHigh();
        Integer bpLow = request.getBloodPressureLow();
        Integer spO2 = request.getSpO2();

        if (temp != null && (temp >= 38.5 || temp < 35.0)) {
            return true;
        }
        if (pulse != null && (pulse > 130 || pulse < 50)) {
            return true;
        }
        if (resp != null && (resp > 30 || resp < 10)) {
            return true;
        }
        if (bpHigh != null && (bpHigh >= 160 || bpHigh < 80)) {
            return true;
        }
        if (bpLow != null && (bpLow >= 120 || bpLow < 40)) {
            return true;
        }
        if (spO2 != null && spO2 < 92) {
            return true;
        }

        return false;
    }

    // 2. 1日分のバイタル取得
    public List<VitalRecord> getDailyVitals(Long patientId, String date) {
        List<VitalRecord> result = new ArrayList<>();

        LocalDate targetDate = LocalDate.parse(date);
        LocalDateTime startOfDay = targetDate.atStartOfDay();
        LocalDateTime endOfDay = targetDate.atTime(LocalTime.MAX);

        List<VitalRecord> rawRecords =
                vitalRepository.findByPatientIdAndRecordedAtBetweenOrderByRecordedAtDescIdDesc(
                        patientId,
                        startOfDay,
                        endOfDay
                );

        for (VitalRecord raw : rawRecords) {
            VitalRecord vitalOnly = new VitalRecord();
            vitalOnly.setId(raw.getId());
            vitalOnly.setPatientId(raw.getPatientId());
            vitalOnly.setRecordedAt(raw.getRecordedAt());

            vitalOnly.setBodyTemperature(raw.getBodyTemperature());
            vitalOnly.setPulseRate(raw.getPulseRate());
            vitalOnly.setRespiratoryRate(raw.getRespiratoryRate());
            vitalOnly.setBloodPressureHigh(raw.getBloodPressureHigh());
            vitalOnly.setBloodPressureLow(raw.getBloodPressureLow());
            vitalOnly.setSpO2(raw.getSpO2());

            result.add(vitalOnly);
        }

        return result;
    }

    // 削除
    @Transactional
    public void deleteVital(Long patientId, Long recordedId) {
        vitalRepository.deleteById(recordedId);
    }
}