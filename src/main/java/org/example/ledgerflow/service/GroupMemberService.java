package org.example.ledgerflow.service;

import org.example.ledgerflow.dto.group.AddGroupMemberRequest;
import org.example.ledgerflow.dto.group.GroupMemberResponse;
import org.example.ledgerflow.model.Group;
import org.example.ledgerflow.model.GroupMember;
import org.example.ledgerflow.model.Member;
import org.example.ledgerflow.model.RoleType;
import org.example.ledgerflow.repository.GroupMemberRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class GroupMemberService {

    private final GroupMemberRepository groupMemberRepository;
    private final GroupService groupService;
    private final MemberService memberService;

    public GroupMemberService(
            GroupMemberRepository groupMemberRepository,
            GroupService groupService,
            MemberService memberService
    ) {
        this.groupMemberRepository = groupMemberRepository;
        this.groupService = groupService;
        this.memberService = memberService;
    }

    /*
     *  新增群組成員(GroupMember)
     * */
    @Transactional
    public GroupMemberResponse addGroupMember(AddGroupMemberRequest dto, Integer currentMemberId) {
        // 不可新增 OWNER
        if (dto.role() == RoleType.OWNER) {
            throw new RuntimeException("不可新增群組擁有者");
        }

        // 禁止對自己進行新增操作
        // 理論上禁止加入自己的操作應該會被下面的 "已經是群組成員" 擋下
        // 不過加入這段會讓意圖更明確
        if (currentMemberId.equals(dto.memberId())) {
            throw new RuntimeException("禁止將自己加入群組");
        }

        // 確認 current member 是否在群組內
        GroupMember currentGroupMember = groupMemberRepository.findByGroupIdAndMemberId(dto.groupId(), currentMemberId)
                .orElseThrow(() -> new RuntimeException("非該群組成員"));

        // 確認 current member 是否有足夠的權限
        if (!currentGroupMember.canEditGroup()) { // 無修改群組的權限
            throw new RuntimeException("權限不足");
        }
        if (!currentGroupMember.isOwner() && dto.role() == RoleType.ADMIN) { // 非 OWNER 想加入新 ADMIN
            throw new RuntimeException("權限不足");
        }

        // 確認 想加入的 member 是不是已經在群組內了
        if (groupMemberRepository.existsByGroupIdAndMemberId(dto.groupId(), dto.memberId())) {
            throw new RuntimeException("想加入的成員已經是群組成員");
        }

        // 建立新的 GroupMember Entity
        Group group = groupService.getGroupEntity(dto.groupId());
        Member member = memberService.getMemberEntity(dto.memberId());
        GroupMember newGroupMember = GroupMember.builder()
                .group(group)
                .member(member)
                .role(dto.role())
                .build();

        // 將新 GroupMember 放入資料表內
        GroupMember savedGroupMember = groupMemberRepository.save(newGroupMember);

        return convertToResponse(savedGroupMember);
    }

    private GroupMemberResponse convertToResponse(GroupMember groupMember) {
        return new GroupMemberResponse(
                groupMember.getId(),
                groupMember.getGroup().getId(),
                groupMember.getGroup().getName(),
                groupMember.getMember().getId(),
                groupMember.getMember().getName(),
                groupMember.getMember().getEmail(),
                groupMember.getRole(),
                groupMember.getJoinedAt()
        );
    }
}
