package com.mc.domain.work.model.entity;

import com.mc.domain.work.model.BaseWorkEntity;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
public class TaskMember extends BaseWorkEntity {

    private UUID taskId;
    private UUID userId;
    private Long columnId;
    private UUID colValueId;
    private String role;
    private UUID createdBy;
    private UUID deletedBy;
    private UUID updatedBy;
    private LocalDateTime joinedAt;
    private LocalDateTime deletedAt;

    public TaskMember() {}

    public TaskMember(Long id, UUID taskId, UUID userId, String role, UUID createdBy, UUID deletedBy, UUID updatedBy,
                      Long columnId, UUID colValueId, LocalDateTime joinedAt, LocalDateTime deletedAt, boolean deleted, LocalDateTime createdAt, LocalDateTime updatedAt) {
        super(id, createdAt, updatedAt, deleted);
        this.taskId = taskId;
        this.userId = userId;
        this.role = role;
        this.createdBy = createdBy;
        this.deletedBy = deletedBy;
        this.updatedBy = updatedBy;
        this.columnId = columnId;
        this.colValueId = colValueId;
        this.joinedAt = joinedAt;
        this.deletedAt = deletedAt;
    }

    public static TaskMember addMember(UUID taskId, UUID userId, Long columnId, UUID colValueId,  String role) {
        TaskMember member = new TaskMember();
        member.initNew(null);
        member.taskId = taskId;
        member.userId = userId;
        member.role = role;
        member.createdBy = userId;
        member.joinedAt = LocalDateTime.now();
        member.columnId = columnId;
        member.colValueId = colValueId;
        return member;
    }

    public static TaskMember removeMember(TaskMember taskMember, UUID userId) {
        taskMember.deletedBy = userId;
        taskMember.deletedAt = LocalDateTime.now();
        taskMember.markDeleted();
        return taskMember;
    }

}