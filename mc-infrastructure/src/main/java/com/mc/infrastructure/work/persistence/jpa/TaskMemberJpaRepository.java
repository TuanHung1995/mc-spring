package com.mc.infrastructure.work.persistence.jpa;

import com.mc.infrastructure.work.persistence.model.TaskMemberJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface TaskMemberJpaRepository extends JpaRepository<TaskMemberJpaEntity, Long> {

    TaskMemberJpaEntity findByTaskIdAndUserId(UUID taskId, UUID userId);

    TaskMemberJpaEntity findByColValueIdAndUserId(UUID colValueId, UUID userId);

}
