package com.mc.application.work.port.out;

import com.mc.application.work.dto.external.ExternalUserDto;

import java.util.List;
import java.util.Set;
import java.util.UUID;

public interface IamUserQueryPort {

    List<ExternalUserDto> findUsersByIdsAndEmailContains(Set<UUID> userIds, String emailKeyword);

}
