package com.roitech.itsm.domain.ticket.repository;

import com.roitech.itsm.domain.ticket.entity.Ticket;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.Repository;

import java.util.Optional;

/**
 * 필요한 메서드만 열기 위해 Repository를 상속한다. (이유는 UserRepository 주석 참고)
 * 조회 메서드의 delYn에는 "N"을 넘긴다.
 */
public interface TicketRepository extends Repository<Ticket, Long> {

    Ticket save(Ticket ticket);

    Optional<Ticket> findByIdAndDelYn(Long id, String delYn);

    Page<Ticket> findAllByDelYn(String delYn, Pageable pageable);

    // 내가 요청한 티켓 목록
    Page<Ticket> findAllByRequesterIdAndDelYn(Long requesterId, String delYn, Pageable pageable);

    // 내가 담당하는 티켓 목록
    Page<Ticket> findAllByAssigneeIdAndDelYn(Long assigneeId, String delYn, Pageable pageable);
}
