package org.example.ledgerflow.controller;

import jakarta.validation.Valid;
import org.example.ledgerflow.dto.group.AddGroupMemberRequest;
import org.example.ledgerflow.dto.group.GroupMemberResponse;
import org.example.ledgerflow.service.GroupMemberService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/group-members")
@CrossOrigin(origins = "http://localhost:3000")
public class GroupMemberController {

    private final GroupMemberService groupMemberService;

    public GroupMemberController(GroupMemberService groupMemberService) {
        this.groupMemberService = groupMemberService;
    }

    /*
     *  新增成員到群組內
     * */
    @PostMapping
    public ResponseEntity<GroupMemberResponse> addGroupMember(
            @Valid @RequestBody AddGroupMemberRequest request,
            @RequestAttribute("currentMemberId") Integer currentMemberId
    ) {
        GroupMemberResponse response = groupMemberService.addGroupMember(request, currentMemberId);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
