package com.mc.domain.work.service;

import com.mc.domain.work.model.entity.BoardMember;

import java.util.List;
import java.util.UUID;

public interface BoardDomainService {

    void addTaskMember(String email, String taskId, String boardId);

//    List<BoardMember> searchMembers(String keyword, UUID excludeUserId);

}
