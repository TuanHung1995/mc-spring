package com.mc.infrastructure.work.persistence.repository;

import com.mc.domain.work.model.entity.TaskMember;
import com.mc.domain.work.repository.TaskMemberRepository;
import com.mc.infrastructure.work.persistence.jpa.TaskMemberJpaRepository;
import com.mc.infrastructure.work.persistence.mapper.TaskMemberPersistenceMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TaskMemberRepositoryImpl implements TaskMemberRepository {

    private final TaskMemberJpaRepository jpaRepository;
    private final TaskMemberPersistenceMapper mapper;

    @Override
    public TaskMember save(TaskMember member) {
        return mapper.toDomain(jpaRepository.save(mapper.toEntity(member)));
    }

    @Override
    public TaskMember findByTaskIdAndUserId(UUID taskId, UUID userId) {
        return mapper.toDomain(jpaRepository.findByTaskIdAndUserId(taskId, userId));
    }

    @Override
    public TaskMember findByColValueIdAndUserId(UUID colValueId, UUID userId) {
        return mapper.toDomain(jpaRepository.findByColValueIdAndUserId(colValueId, userId));
    }

}
