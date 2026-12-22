package com.example.electronic_medical_recordVer20.overview.setting;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;

@RestController
@RequestMapping("/api/patients")
public class OverviewSettingController {

    private final OverviewSettingRepository overviewSettingRepository;

    public OverviewSettingController(OverviewSettingRepository overviewSettingRepository) {
        this.overviewSettingRepository = overviewSettingRepository;
    }


    //セットを登録
    @PostMapping("/overview/setting")
    public ResponseEntity<OverviewSetting> saveSetting(@RequestBody OverviewSetting setting) {
        if (setting.getPatientId() != null) {
            overviewSettingRepository.findByPatientId(setting.getPatientId())
                .ifPresent(existing -> setting.setId(existing.getId()));
        }
        OverviewSetting savedSetting = overviewSettingRepository.save(setting);
        return ResponseEntity.ok(savedSetting);
    }

    // 登録されているセットを出力する窓口 
    @GetMapping("/{patientId}/overview/setting")
    public ResponseEntity<OverviewSetting> getSettingByPatientId(@PathVariable Long patientId) {
        return overviewSettingRepository.findByPatientId(patientId)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping({"/", "/health"})
    public Map<String, String> health() {
        return Map.of("status", "ok");
    }
}