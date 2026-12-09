package com.mc.infrastructure.work.persistence.jpa;

import com.mc.infrastructure.work.persistence.model.TaskMemberJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TaskMemberJpaRepository extends JpaRepository<TaskMemberJpaEntity, Long> {
}
