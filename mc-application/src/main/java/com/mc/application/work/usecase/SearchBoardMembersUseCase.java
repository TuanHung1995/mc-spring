package com.mc.application.work.usecase;

import com.mc.application.work.dto.external.ExternalUserDto;
import com.mc.application.work.dto.response.BoardMemberResponse;
import com.mc.application.work.port.out.IamUserQueryPort;
import com.mc.domain.work.model.entity.BoardMember;
import com.mc.domain.work.repository.BoardMemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SearchBoardMembersUseCase {

    private final BoardMemberRepository boardMemberRepository;
    private final IamUserQueryPort iamUserQueryPort;

    public List<BoardMemberResponse> execute(UUID boardId, String emailKeyword) {
        // 1. Fetch domain entities from Work DB via Domain Repository
        List<BoardMember> boardMembers = boardMemberRepository.findAllByBoardId(boardId);
        if (boardMembers.isEmpty()) {
            return Collections.emptyList();
        }

        // 2. Extract distinct user IDs belonging to this board
        Set<UUID> memberUserIds = boardMembers.stream()
                .map(BoardMember::getUserId)
                .collect(Collectors.toSet());

        // 3. Query IAM context for matching users (filtering by IDs and email substring)
        String sanitizedKeyword = (emailKeyword != null) ? emailKeyword.trim() : "";
        List<ExternalUserDto> matchedUsers = iamUserQueryPort.findUsersByIdsAndEmailContains(
                memberUserIds,
                sanitizedKeyword
        );

        if (matchedUsers.isEmpty()) {
            return Collections.emptyList();
        }

        // 4. Index board membership metadata by userId for O(1) in-memory lookup
        Map<UUID, BoardMember> membershipByUserId = boardMembers.stream()
                .collect(Collectors.toMap(
                        BoardMember::getUserId,
                        Function.identity(),
                        (existing, replacement) -> existing
                ));

        // 5. Merge IAM user profiles with Work board membership metadata into Application DTOs
        return matchedUsers.stream()
                .map(user -> {
                    BoardMember membership = membershipByUserId.get(parseUUID(user.id()));
                    return new BoardMemberResponse(
                            parseUUID(user.id()),
                            user.email(),
                            user.fullName(),
                            user.avatarUrl(),
                            membership.getRoleId(),
                            membership.getJoinedAt()
                    );
                })
                .toList();
    }


    /**
     * Parses a UUID string into a UUID object, throwing an exception for invalid formats.
     *
     * @param uuidStr the UUID string to parse
     * @return the parsed UUID object
     * @throws IllegalArgumentException if the input string is not a valid UUID format
     */
    public UUID parseUUID(String uuidStr) {
        try {
            return UUID.fromString(uuidStr);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Invalid UUID format: " + uuidStr, e);
        }
    }

}
