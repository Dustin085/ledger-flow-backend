package org.example.ledgerflow.service;

import org.example.ledgerflow.dto.record.CreateRecordRequest;
import org.example.ledgerflow.dto.record.RecordResponse;
import org.example.ledgerflow.model.Category;
import org.example.ledgerflow.model.Group;
import org.example.ledgerflow.model.Member;
import org.example.ledgerflow.repository.RecordRepository;
import org.springframework.stereotype.Service;
import org.example.ledgerflow.model.Record;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class RecordService {
    private final RecordRepository recordRepository;
    private final CategoryService categoryService;
    private final GroupService groupService;
    private final MemberService memberService;

    public RecordService(
            RecordRepository recordRepository,
            CategoryService categoryService,
            GroupService groupService,
            MemberService memberService
    ) {
        this.recordRepository = recordRepository;
        this.categoryService = categoryService;
        this.groupService = groupService;
        this.memberService = memberService;
    }

    /*
     *  在特定群組新增一筆 record
     * */
    public RecordResponse createRecord(CreateRecordRequest dto, Integer currentMemberId) {
        Record record = new Record();

        // 利用 memberService 撈出 建立者的 Entity
        Member createdByMember = memberService.getMemberEntity(currentMemberId);
        record.setCreatedBy(createdByMember);
        record.setUpdatedBy(createdByMember);

        // 利用 groupService 撈出 Group Entity
        Group group = groupService.getGroupEntity(dto.groupId());
        record.setGroup(group);

        // 利用 categoryService 撈出 Category Entity
        Category category = categoryService.getCategoryEntity(dto.categoryId());
        record.setCategory(category);


        record.setTitle(dto.title());
        record.setAmount(dto.amount());
        record.setRecordDate(dto.recordDate());

        Record savedRecord = recordRepository.save(record);

        return convertToResponse(savedRecord);
    }

    /*
     *  撈出特定群組底下的所有 records
     * */
    public List<RecordResponse> getRecordsByGroup(Integer groupId) {
        return recordRepository.findByGroupId(groupId).stream()
                // this::funcName => 明確表示我要傳遞方法(Method Reference)，
                // Java 不像 JS 可以直接使用 this.funcName 取得函式本身(function object)
                .map(this::convertToResponse)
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
                record.getCreatedBy().getId(),
                record.getCreatedBy().getName(),
                record.getUpdatedBy().getId(),
                record.getUpdatedBy().getName(),
                record.getRecordDate(),
                record.getCreatedAt(),
                record.getUpdatedAt()
        );
    }
}
