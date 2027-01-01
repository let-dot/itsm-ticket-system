package com.roitech.itsm.domain.ticket.repository;

import com.roitech.itsm.domain.ticket.entity.TicketComment;
import org.springframework.data.repository.Repository;

import java.util.List;
import java.util.Optional;

/** 조회 메서드의 delYn에는 "N"을 넘긴다. */
public interface TicketCommentRepository extends Repository<TicketComment, Long> {

    TicketComment save(TicketComment comment);

    Optional<TicketComment> findByIdAndDelYn(Long id, String delYn);

    // 티켓의 댓글 목록 (작성 순)
    List<TicketComment> findAllByTicketIdAndDelYnOrderByIdAsc(Long ticketId, String delYn);
}
