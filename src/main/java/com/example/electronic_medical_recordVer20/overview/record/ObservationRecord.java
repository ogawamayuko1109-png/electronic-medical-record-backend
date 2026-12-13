package com.example.electronic_medical_recordVer20.overview.record;

import jakarta.persistence.*;
import java.time.LocalDateTime;

//観察のエンティティ
@Entity
@Table(name = "observation_records")
public class ObservationRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long patientId;

    @Column(nullable = false)
    private LocalDateTime recordedAt;

    @Column(nullable = false)
    private String itemCode; //観察項目のこと

    @Column(nullable = false)
    private String optionValue; //観察した結果

    public ObservationRecord() {
    }

    public ObservationRecord(Long  patientId,LocalDateTime recordedAt,String itemCode,String optionValue) {
        this.patientId = patientId;
        this.recordedAt = recordedAt;
        this.itemCode = itemCode;
        this.optionValue = optionValue;
    }

    public  Long getId() {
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

    public String getItemCode() {
        return itemCode;
    }
    public void setItemCode(String itemCode) {
        this.itemCode = itemCode;
    }

    public String getOptionValue() {
        return optionValue;
    }

    public void setOptionValue(String optionValue) {
        this.optionValue = optionValue;
    }
}