package com.example.electronic_medical_recordVer20.overview.setting;

import jakarta.persistence.*;

@Entity
@Table(name = "overview_settings")
public class OverviewSetting {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // どの患者のセット設定か（1患者1件で上書き）
    @Column(nullable = false, unique = true)
    private Long patientId;

    // 観察項目一覧のJSON文字列
    @Column(columnDefinition = "TEXT")
    private String itemsJson;

    // ゲッター・セッター
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getPatientId() { return patientId; }
    public void setPatientId(Long patientId) { this.patientId = patientId; }

    public String getItemsJson() { return itemsJson; }
    public void setItemsJson(String itemsJson) { this.itemsJson = itemsJson; }
}