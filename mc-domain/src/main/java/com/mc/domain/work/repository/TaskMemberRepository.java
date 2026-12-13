package com.mc.domain.work.repository;

import com.mc.domain.work.model.entity.BoardMember;
import com.mc.domain.work.model.entity.TaskMember;

import java.util.UUID;

public interface TaskMemberRepository {

    TaskMember save(TaskMember taskMember);

    TaskMember findByTaskIdAndUserId(UUID taskId, UUID userId);

    TaskMember findByColValueIdAndUserId(UUID colValueId, UUID userId);

}
