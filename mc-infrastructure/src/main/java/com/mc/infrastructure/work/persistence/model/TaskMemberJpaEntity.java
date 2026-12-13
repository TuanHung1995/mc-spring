package com.mc.infrastructure.work.persistence.model;

import com.mc.infrastructure.core.persistence.model.BaseLongJpaEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "work_task_members")
@Getter
@Setter
public class TaskMemberJpaEntity extends BaseLongJpaEntity {

    @Column(name = "task_id", columnDefinition = "BINARY(16)")
    private UUID taskId;

    @Column(name = "user_id", columnDefinition = "BINARY(16)")
    private UUID userId;

    @Column(name = "role")
    private String role;

    @Column(name = "deleted_by", columnDefinition = "BINARY(16)")
    private UUID deletedBy;

    @Column(name = "column_id")
    private Long columnId;

    @Column(name = "col_val_id", columnDefinition = "BINARY(16)")
    private UUID colValueId;

    @Column(name = "joined_at")
    private LocalDateTime joinedAt;

    @Column(name = "deleted_at")
    private LocalDateTime deletedAt;

}
