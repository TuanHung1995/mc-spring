package com.mc.infrastructure.acl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Set;
import java.util.UUID;

/**
 * Infrastructure Adapter implementing the Outbound Port to communicate with the IAM context.
 * In a Modular Monolith, this delegates to an internal Facade/Service of IAM.
 * In Microservices, this can be swapped with a FeignClient or WebClient without touching UseCases.
 */
@Component
@RequiredArgsConstructor
public class IamUserQueryAdapter implements IamUserQueryPort {

    private final IamInternalUserFacade iamInternalUserFacade;

    @Override
    public List<ExternalUserDto> findUsersByIdsAndEmailContains(Set<UUID> userIds, String emailKeyword) {
        // Delegates query to IAM context (which executes: WHERE id IN (:userIds) AND is_deleted = 0 AND email LIKE %:emailKeyword%)
        return iamInternalUserFacade.searchActiveUsersInIds(userIds, emailKeyword).stream()
                .map(iamUser -> new ExternalUserDto(
                        iamUser.id(),
                        iamUser.email(),
                        iamUser.fullName(),
                        iamUser.avatarUrl()
                ))
                .toList();
    }
}
