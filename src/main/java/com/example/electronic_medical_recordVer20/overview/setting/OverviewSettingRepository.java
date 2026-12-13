package com.example.electronic_medical_recordVer20.overview.setting;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OverviewSettingRepository extends JpaRepository<OverviewSetting, Long> {
    
    // 患者IDを指定して、その患者のセット設定を1件取得する
    Optional<OverviewSetting> findByPatientId(Long patientId);
}