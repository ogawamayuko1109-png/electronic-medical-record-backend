package com.example.electronic_medical_recordVer20.overview.record;

import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDateTime;
import java.util.List;

//バイタルサービスから指示されて、バイタルエンティティに保存する
public interface VitalRecordRepository extends JpaRepository<VitalRecord, Long> {
    List<VitalRecord> findByPatientIdAndRecordedAtBetweenOrderByRecordedAtDescIdDesc(
        Long patientId,
        LocalDateTime startAt,
        LocalDateTime endAt
);
}