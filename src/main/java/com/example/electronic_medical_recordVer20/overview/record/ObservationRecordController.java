package com.example.electronic_medical_recordVer20.overview.record;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.http.ResponseEntity;

import java.util.List;


//観察項目の個別入力。観察サービスへ変更登録の指示出し
@RestController
@RequestMapping("/api/patients")
public class ObservationRecordController {
    
    private final ObservationRecordService observationService;

    public ObservationRecordController(ObservationRecordService observationService) {
        this.observationService = observationService;       
    }

    //個別観察項目取得
    @GetMapping("/{patientId}/observations")
    public List<ObservationRecord> getObservationRecord(
        @PathVariable Long patientId,
        @RequestParam String date,
        @RequestParam String itemCode) {
        return observationService.getDailyObservations(patientId,date,itemCode);
    }
    

    //個別観察項目登録
    @PostMapping("/{patientId}/observations")
    public ObservationRecord createObservationRecord(
            @PathVariable Long patientId,
            @RequestBody ObservationRecord request) {
        request.setPatientId(patientId);
        return observationService.saveObservation(request);
    } 

    //個別観察項目削除
    @DeleteMapping("/{patientId}/observations/{recordedId}")
    public ResponseEntity<Void> deleteObservationRecord(
            @PathVariable Long patientId,
            @PathVariable Long recordedId) {
        observationService.deleteObservation(patientId,recordedId);
        return ResponseEntity.noContent().build();
        }
}