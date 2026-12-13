package com.example.electronic_medical_recordVer20.overview.record;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalTime;
import java.time.LocalDate;
import java.time.LocalDateTime;

import java.util.List;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

//観察項目の個別入力。観察サービスへ変更登録の指示出し
@Service
public class ObservationRecordService {
    
    private final ObservationRecordRepository observationRepository;

    public ObservationRecordService(ObservationRecordRepository observationRepository) {
        this.observationRepository = observationRepository;
    }

    // 個別入力の観察項目を保存
    @Transactional
    public ObservationRecord saveObservation (ObservationRecord record) {
        if (record == null) {
        return null;
        }
        String value = record.getOptionValue();
        if (value != null) {
        record.setOptionValue(value.trim());
        }
        return observationRepository.save(record);
    }

    //一括入力した観察項目を1つずつに分割して保存する
    @Transactional
    public List<ObservationRecord> saveBulkObservations(
            Long patientId,
            LocalDateTime recordedAt,
            List<ObservationRecord> observationItems) {

        List<ObservationRecord> savedList = new ArrayList<>();
        if (patientId == null || recordedAt == null || observationItems == null || observationItems.isEmpty()) {
            return savedList;
        }

        for (ObservationRecord item : observationItems) {
        if (item == null) {
            continue;
        }

        String value = item.getOptionValue();
        if (value == null || value.isBlank()) {
            continue;
        }

            ObservationRecord record = new ObservationRecord(
                    patientId,
                    recordedAt,
                    item.getItemCode(),
                    value.trim()
            );
            savedList.add(observationRepository.save(record));
        }

        return savedList;
    }

    //一括取得のために、最新の情報を観察項目としてまとめる
    public List<ObservationRecord> getObservationsInPeriod(
        Long patientId,
        LocalDateTime startAt,
        LocalDateTime endAt) {
    List<ObservationRecord> result = new ArrayList<>();
    if (patientId == null || startAt == null || endAt == null || startAt.isAfter(endAt)) {
        return result;
    }

    List<ObservationRecord> rawRecords =
            observationRepository.findByPatientIdAndRecordedAtBetweenOrderByRecordedAtDescIdDesc(
                    patientId,
                    startAt,
                    endAt
            );

    if (rawRecords == null || rawRecords.isEmpty()) {
        return result;
    }

    // すでに最新を拾った「日付 + itemCode」を記録するセット
    Set<String> seenKeys = new HashSet<>();

    for (ObservationRecord record : rawRecords) {
        if (record == null || record.getRecordedAt() == null || record.getItemCode() == null) {
            continue;
        }

        LocalDate recordDate = record.getRecordedAt().toLocalDate();
        String key = recordDate + "_" + record.getItemCode();

        // OrderByRecordedAtDescIdDesc 順なので、最初に出てきたものがその日・その項目の最新
        if (seenKeys.add(key)) {
            result.add(record);
        }
    }

    return result;
}
   
    //個別観察項目（1日分の過去の記録も合わせて取得）
    public List<ObservationRecord> getDailyObservations(Long patientId,String date,String itemCode) {
        List<ObservationRecord> result = new ArrayList<>();
        if (patientId == null || date == null || date.isBlank() || itemCode == null) {
            return result;
        }

        //文字列のdateから、その日の 00:00:00 〜 23:59:59.999999999 を作る
        LocalDate targetDate = LocalDate.parse(date);
        LocalDateTime startOfDay = targetDate.atStartOfDay();
        LocalDateTime endOfDay = targetDate.atTime(LocalTime.MAX);

        // その患者・その日のレコードをDBから取得
        List<ObservationRecord> rawRecords =
                observationRepository.findByPatientIdAndRecordedAtBetweenOrderByRecordedAtDescIdDesc(
                    patientId,
                    startOfDay,
                    endOfDay
                ); 

        if (rawRecords == null ) {
            return result;
        }

        // 測定回分ループして、指定された観察項目だけを詰める
        for (ObservationRecord record : rawRecords) {
        if (itemCode.equals(record.getItemCode())) {
            result.add(record);
        }
    }
        return result;
    }

     //削除
    @Transactional
    public void deleteObservation(Long patientId, Long recordedId) {
        if (recordedId == null) {
            return;
        }
        observationRepository.deleteById(recordedId);
    }
}

