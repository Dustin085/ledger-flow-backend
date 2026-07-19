package org.example.ledgerflow.service;

import org.example.ledgerflow.model.Group;
import org.example.ledgerflow.repository.GroupRepository;
import org.springframework.stereotype.Service;

@Service
public class GroupService {

    private final GroupRepository groupRepository;

    public GroupService(GroupRepository groupRepository) {
        this.groupRepository = groupRepository;
    }

    /*
    *  撈出 Group Entity => 內部使用
    * */
    public Group getGroupEntity(Integer id) {
        return groupRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("找不到此群組"));
    }
}
