package com.mc.infrastructure.work.persistence.repository;

import com.mc.domain.work.model.entity.TaskMember;
import com.mc.domain.work.repository.TaskMemberRepository;
import com.mc.infrastructure.work.persistence.jpa.TaskMemberJpaRepository;
import com.mc.infrastructure.work.persistence.mapper.TaskMemberPersistenceMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TaskMemberRepositoryImpl implements TaskMemberRepository {

    private final TaskMemberJpaRepository jpaRepository;
    private final TaskMemberPersistenceMapper mapper;

    @Override
    public TaskMember save(TaskMember member) {
        return mapper.toDomain(jpaRepository.save(mapper.toEntity(member)));
    }

}
