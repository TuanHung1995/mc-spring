package com.mc.domain.work.repository;

import com.mc.domain.work.model.entity.BoardMember;
import com.mc.domain.work.model.entity.TaskMember;

public interface TaskMemberRepository {

    TaskMember save(TaskMember taskMember);

}
