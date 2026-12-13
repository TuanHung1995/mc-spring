package com.mc.infrastructure.work.persistence.mapper;

import com.mc.domain.work.model.entity.TaskMember;
import com.mc.infrastructure.work.persistence.model.TaskMemberJpaEntity;
import org.springframework.stereotype.Component;

@Component
public class TaskMemberPersistenceMapper {

    public TaskMemberJpaEntity toEntity(TaskMember domain) {
        if (domain == null) return null;

        TaskMemberJpaEntity entity = new TaskMemberJpaEntity();
        entity.setId(domain.getId());
        entity.setUserId(domain.getUserId());
        entity.setTaskId(domain.getTaskId());
        entity.setRole(domain.getRole());
        entity.setCreatedById(domain.getCreatedBy());
        entity.setUpdatedById(domain.getUpdatedBy());
        entity.setDeletedBy(domain.getDeletedBy());
        entity.setDeletedAt(domain.getDeletedAt());
        entity.setCreatedAt(domain.getCreatedAt());
        entity.setUpdatedAt(domain.getUpdatedAt());
//        entity.setDeleted(domain.isDeleted());
        entity.setJoinedAt(domain.getJoinedAt());
        entity.setColumnId(domain.getColumnId());
        entity.setColValueId(domain.getColValueId());
        return entity;
    }

    public TaskMember toDomain(TaskMemberJpaEntity entity) {
        if (entity == null) return null;

        return new TaskMember(
                entity.getId(),
                entity.getTaskId(),
                entity.getUserId(),
                entity.getRole(),
                entity.getCreatedById(),
                entity.getDeletedBy(),
                entity.getUpdatedById(),
                entity.getColumnId(),
                entity.getColValueId(),
                entity.getJoinedAt(),
                entity.getDeletedAt(),
                entity.getDeleted(),
                entity.getCreatedAt(),
                entity.getUpdatedAt()
        );
    }

}
