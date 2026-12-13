package com.example.electronic_medical_recordVer20.overview.record;

import com.example.electronic_medical_recordVer20.overview.setting.OverviewSetting;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;

// 観察項目を登録（一括入力時、個別入力時）するとき、モーダル開く瞬間に観察項目をコピーする。
@Service
public class ObservationSnapshotService {

    private final ObjectMapper objectMapper;

    public ObservationSnapshotService(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    public record ObservationSnapshotItem(String itemCode, String optionValue) {}

    public List<ObservationSnapshotItem> createBulkSnapshotFromSetting(
            Long patientId,
            OverviewSetting setting) {

        List<ObservationSnapshotItem> copiedList = new ArrayList<>();
        if (patientId == null || setting == null) {
            return copiedList;
        }

        String itemsJson = setting.getItemsJson();
        if (itemsJson == null || itemsJson.isBlank()) {
            return copiedList;
        }

        try {
            JsonNode root = objectMapper.readTree(itemsJson);
            if (!root.isArray()) {
                return copiedList;
            }

           for (JsonNode node : root) {
                String code = node.path("itemCode").asString();
                if (code == null || code.isBlank()) {
                    code = node.path("itemId").asString();
                }
                if (code != null) {
                    code = code.trim();
                    if (!code.isEmpty()) {
                        copiedList.add(new ObservationSnapshotItem(code, ""));
                    }
                }
            }
        } catch (Exception e) {
            throw new IllegalStateException("itemsJson の解析に失敗しました", e);
        }

        return copiedList;
    }

    // 個別入力モーダル用：選択した1項目をコピー
    public ObservationSnapshotItem createSingleSnapshot(Long patientId, String itemCode) {
        if (patientId == null || itemCode == null || itemCode.isBlank()) {
            return null;
        }
        return new ObservationSnapshotItem(itemCode.trim(), "");
    }
}