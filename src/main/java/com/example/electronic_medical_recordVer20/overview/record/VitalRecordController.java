package com.example.electronic_medical_recordVer20.overview.record;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

// バイタル個別登録、変更、削除をバイタルサービスに指示。⇒個別登録のバイタル自体はバイタルサービスで基準値判定を受ける
@RestController
@RequestMapping("/api/patients")
public class VitalRecordController {

    public record VitalCreateResponse(VitalRecord record, List<String> alerts) {}

    private final VitalRecordService vitalService;

    public VitalRecordController(VitalRecordService vitalService) {
        this.vitalService = vitalService;
    }

    // 個別バイタル取得
    @GetMapping("/{patientId}/vitals")
    public List<VitalRecord> getVitalRecord(
            @PathVariable Long patientId,
            @RequestParam String date) {
        return vitalService.getDailyVitals(patientId, date);
    }

    // 個別バイタル登録
    @PostMapping("/{patientId}/vitals")
    public VitalCreateResponse createVitalRecord(
            @PathVariable Long patientId,
            @RequestBody VitalRecord request) {
        if (request.getPatientId() == null) {
            request.setPatientId(patientId);
        }
        VitalRecordService.VitalSaveResult result = vitalService.saveVitalWithAlerts(request);
        return new VitalCreateResponse(result.record(), result.alerts());
    }

    // 個別バイタル削除
    @DeleteMapping("/{patientId}/vitals/{recordedId}")
    public ResponseEntity<Void> deleteVitalRecord(
            @PathVariable Long patientId,
            @PathVariable Long recordedId) {
        vitalService.deleteVital(patientId, recordedId);
        return ResponseEntity.noContent().build();
    }
}