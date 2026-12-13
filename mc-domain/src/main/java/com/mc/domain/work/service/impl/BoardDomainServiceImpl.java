package com.mc.domain.work.service.impl;

import com.mc.domain.core.port.out.MailSender;
import com.mc.domain.work.repository.BoardMemberRepository;
import com.mc.domain.work.service.BoardDomainService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Slf4j
@RequiredArgsConstructor
@Transactional
public class BoardDomainServiceImpl implements BoardDomainService {

    @Qualifier("coreMailSender")
    private final MailSender mailSender;

    private final BoardMemberRepository boardMemberRepository;

    @Override
    public void addTaskMember(String email, String taskId, String boardId) {

    }

//    @Override
//    @Transactional(readOnly = true)
//    public List<BoardMember> searchMembers(String keyword, UUID excludeUserId) {
//        return boardMemberRepository.searchMember(keyword).stream()
//                .filter(member -> !member.getUserId().equals(excludeUserId))
//                .toList();
//    }

//    HELPER
    private void sendMail(
            String email, String subject, boolean isDev,
            String rootApiUrl, String apiUrl, String port,
            String devUrl, String appUrl, String token, String content, boolean useLink
    ) {

        String rootUrl;

        if (isDev) {
            rootUrl = devUrl + port;
        } else {
            rootUrl = appUrl;
        }

        String link = rootUrl + rootApiUrl + apiUrl + token;
        String body = content + link;

        if (!useLink) {
            body = content;
        }

        mailSender.send(email, subject, body);

    }

}
