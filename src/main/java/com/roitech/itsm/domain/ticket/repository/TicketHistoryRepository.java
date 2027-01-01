package com.roitech.itsm.domain.ticket.repository;

import com.roitech.itsm.domain.ticket.entity.TicketHistory;
import org.springframework.data.repository.Repository;

import java.util.List;

/** 조회 메서드의 delYn에는 "N"을 넘긴다. */
public interface TicketHistoryRepository extends Repository<TicketHistory, Long> {

    TicketHistory save(TicketHistory history);

    // 티켓의 변경 이력 (최신순)
    List<TicketHistory> findAllByTicketIdAndDelYnOrderByIdDesc(Long ticketId, String delYn);
}
