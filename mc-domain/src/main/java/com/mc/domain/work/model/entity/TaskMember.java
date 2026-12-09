package com.mc.domain.work.model.entity;

import com.mc.domain.work.model.BaseWorkEntity;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
public class TaskMember extends BaseWorkEntity {

    private UUID taskId;
    private UUID userId;
    private String role;
    private UUID createdBy;
    private UUID deletedBy;
    private UUID updatedBy;
    private LocalDateTime joinedAt;
    private LocalDateTime deletedAt;

    public TaskMember() {}

    public TaskMember(Long id, UUID taskId, UUID userId, String role, UUID createdBy, UUID deletedBy, UUID updatedBy,
                      LocalDateTime joinedAt, LocalDateTime deletedAt, boolean deleted, LocalDateTime createdAt, LocalDateTime updatedAt) {
        super(id, createdAt, updatedAt, deleted);
        this.taskId = taskId;
        this.userId = userId;
        this.role = role;
        this.createdBy = createdBy;
        this.deletedBy = deletedBy;
        this.updatedBy = updatedBy;
        this.joinedAt = joinedAt;
        this.deletedAt = deletedAt;
    }

    public static TaskMember addMember(UUID taskId, UUID userId, String role) {
        TaskMember member = new TaskMember();
        member.initNew(null);
        member.taskId = taskId;
        member.userId = userId;
        member.role = role;
        member.createdBy = userId;
        member.joinedAt = LocalDateTime.now();
        return member;
    }
}