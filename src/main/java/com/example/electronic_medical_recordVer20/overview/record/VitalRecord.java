package com.example.electronic_medical_recordVer20.overview.record;

import jakarta.persistence.*;
import java.time.LocalDateTime;

//バイタルのエンティティ
@Entity
@Table(name = "vital_records")
public class VitalRecord {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long patientId;          // どの患者の記録か
    private LocalDateTime recordedAt; // 記録された日時

    // --- ① バイタル関係：固定カラム（種類がブレないため、個別に並べる） ---
    private Double bodyTemperature;    // 体温 (例: 36.5)
    private Integer pulseRate;         // 脈拍 (例: 72)
    private Integer respiratoryRate;   // 呼吸数 (例: 18)
    private Integer bloodPressureHigh; // 収縮期血圧 (例: 120)
    private Integer bloodPressureLow;  // 拡張期血圧 (例: 80)
    private Integer spO2;              // SpO2 (例: 98)

    // ゲッター・セッター
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

    public Long getPatientId() {
        return patientId;
    }
    public void setPatientId(Long patientId) {
        this.patientId = patientId;
    }

    public LocalDateTime getRecordedAt() {
        return recordedAt;
    }
    public void setRecordedAt(LocalDateTime recordedAt) {
        this.recordedAt = recordedAt;
    }

    public Double getBodyTemperature() {
        return bodyTemperature;
    }
    public void setBodyTemperature(Double bodyTemperature) {
        this.bodyTemperature = bodyTemperature;
    }

    public Integer getPulseRate() {
        return pulseRate;
    }
    public void setPulseRate(Integer pulseRate) {
        this.pulseRate = pulseRate;
    }

    public Integer getRespiratoryRate() {
        return respiratoryRate;
    }
    public void setRespiratoryRate(Integer respiratoryRate) {
        this.respiratoryRate = respiratoryRate;
    }

    public Integer getBloodPressureHigh() {
        return bloodPressureHigh;
    }
    public void setBloodPressureHigh(Integer bloodPressureHigh) {
        this.bloodPressureHigh = bloodPressureHigh;
    }

    public Integer getBloodPressureLow() {
        return bloodPressureLow;
    }
    public void setBloodPressureLow(Integer bloodPressureLow) {
        this.bloodPressureLow = bloodPressureLow;
    }

    public Integer getSpO2() {
        return spO2;
    }
    public void setSpO2(Integer spO2) {
        this.spO2 = spO2;
    }
}