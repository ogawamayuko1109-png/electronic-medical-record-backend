package com.example.electronic_medical_recordVer20.overview.record;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


//一括入力受付⇒バイタルと観察項目を分けるサービスに渡すだけ
@RestController
@RequestMapping("/api/patients")
public class VitalAndObservationController {

    private final VitalAndObservationSplitService splitService;

    public VitalAndObservationController(VitalAndObservationSplitService splitService){
        this.splitService = splitService;
    }

    // 1. 一括取得
    @GetMapping("/{patientId}/records")
    public ResponseEntity<BatchRecordResponse> getBatchRecord(
            @PathVariable Long patientId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate){
        
        BatchRecordResponse response = splitService.getBatchRecord(patientId, startDate, endDate);
        return ResponseEntity.ok(response);
    }

    // 2. 一括登録
    @PostMapping("/{patientId}/records")
    public ResponseEntity<BatchRecordResponse> createBatchRecord(
            @PathVariable Long patientId, 
            @RequestBody BatchRecordRequest request) {

        BatchRecordResponse saveRecord = splitService.createBatchRecord(patientId, request);
        return ResponseEntity.ok(saveRecord);
    }
}