package org.example.ledgerflow.controller;

import jakarta.validation.Valid;
import org.example.ledgerflow.dto.record.CreateRecordRequest;
import org.example.ledgerflow.dto.ErrorResponse;
import org.example.ledgerflow.dto.record.RecordResponse;
import org.example.ledgerflow.service.RecordService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/records")
@CrossOrigin(origins = "http://localhost:3000")
public class RecordController {

    private final RecordService recordService;

    public RecordController(RecordService recordService) {
        this.recordService = recordService;
    }

    /*
     *  在特定群組內，新增一筆 record
     * */
    @PostMapping
    public ResponseEntity<?> createRecord(
            @Valid @RequestBody CreateRecordRequest request,
            @RequestAttribute("currentMemberId") Integer currentMemberId
    ) {
        try {
            RecordResponse response = recordService.createRecord(request, currentMemberId);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(new ErrorResponse(e.getMessage()));
        }
    }

    /*
     *  查詢特定群組的全部 records
     * */
    @GetMapping("/group/{groupId}")
    public ResponseEntity<?> getGroupRecords(@PathVariable Integer groupId) {
        try {
            List<RecordResponse> records = recordService.getRecordsByGroup(groupId);
            return ResponseEntity.ok(records);
        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }
    }
}
