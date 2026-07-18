package org.example.ledgerflow.service;

import org.example.ledgerflow.dto.record.CreateRecordRequest;
import org.example.ledgerflow.dto.record.RecordResponse;
import org.example.ledgerflow.repository.RecordRepository;
import org.springframework.stereotype.Service;
import org.example.ledgerflow.model.Record;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class RecordService {
    private final RecordRepository recordRepository;

    public RecordService(RecordRepository recordRepository) {
        this.recordRepository = recordRepository;
    }

    /*
     *  在特定群組新增一筆 record
     * */
    public RecordResponse createRecord(CreateRecordRequest dto) {
        Record record = new Record();

        // 檢查 groud_id 是否存在

        // 檢查 category_id 是否存在

        record.setTitle(dto.title());
        record.setAmount(dto.amount());

        Record savedRecord = recordRepository.save(record);

        return convertToResponse(savedRecord);
    }

    /*
     *  撈出特定群組底下的所有 records
     * */
    public List<RecordResponse> getRecordsByGroup(Integer groupId) {
        return recordRepository.findByGroupId(groupId).stream()
                .map(record -> new RecordResponse(
                        record.getId(),
                        record.getAmount(),
                        record.getTitle(),
                        groupId, // 暫代
                        "測試分類", // 暫代
                        groupId,
                        record.getCreatedAt(),
                        record.getUpdatedAt()
                ))
                .collect(Collectors.toList());
    }

    /*
     *  將 Entity 轉換成可回傳給前端的 RecordResponse
     * */
    private RecordResponse convertToResponse(Record record) {
        return new RecordResponse(
                record.getId(),
                record.getAmount(),
                record.getTitle(),
                record.getCategory().getId(),
                record.getCategory().getName(),
                record.getGroup().getId(),
                record.getCreatedAt(),
                record.getUpdatedAt()
        );
    }
}
