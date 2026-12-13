package com.example.electronic_medical_recordVer20.overview.record;

import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDateTime;
import java.util.List;

//観察エンティティに保存を依頼。データの取り出し。
public interface ObservationRecordRepository extends JpaRepository<ObservationRecord, Long> {
    List<ObservationRecord> findByPatientIdAndRecordedAtBetweenOrderByRecordedAtDescIdDesc(
        Long patientId,
        LocalDateTime startAt,
        LocalDateTime endAt
);
}
