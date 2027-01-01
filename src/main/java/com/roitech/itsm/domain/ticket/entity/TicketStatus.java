package com.roitech.itsm.domain.ticket.entity;

/** 티켓 처리 상태 */
public enum TicketStatus {
    OPEN,         // 접수
    IN_PROGRESS,  // 처리 중
    ON_HOLD,      // 보류
    RESOLVED,     // 처리 완료
    CLOSED        // 종료
}
