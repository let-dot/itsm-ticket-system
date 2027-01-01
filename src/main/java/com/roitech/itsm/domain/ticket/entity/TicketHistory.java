package com.roitech.itsm.domain.ticket.entity;

import com.roitech.itsm.domain.user.entity.User;
import com.roitech.itsm.global.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

/**
 * 티켓의 상태/담당자 변경 이력.
 * 이력은 한 번 저장하면 내용을 고치지 않으므로 변경 메서드를 두지 않는다.
 */
@Getter
@Entity
@Table(name = "ticket_histories")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class TicketHistory extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "ticket_id", nullable = false)
    private Ticket ticket;

    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.VARCHAR)
    @Column(name = "change_type", nullable = false, length = 20)
    private HistoryChangeType changeType;

    // 상태 변경이면 상태명, 담당자 변경이면 login_id. 미배정은 null이다.
    @Column(name = "before_value", length = 100)
    private String beforeValue;

    @Column(name = "after_value", length = 100)
    private String afterValue;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "changed_by_id", nullable = false)
    private User changedBy;

    private TicketHistory(Ticket ticket, HistoryChangeType changeType,
                          String beforeValue, String afterValue, User changedBy) {
        this.ticket = ticket;
        this.changeType = changeType;
        this.beforeValue = beforeValue;
        this.afterValue = afterValue;
        this.changedBy = changedBy;
    }

    // 상태 변경 이력
    public static TicketHistory ofStatusChange(Ticket ticket, TicketStatus before, TicketStatus after, User changedBy) {
        return new TicketHistory(ticket, HistoryChangeType.STATUS, before.name(), after.name(), changedBy);
    }

    // 담당자 변경 이력 (before 또는 after가 null이면 미배정을 뜻한다.)
    public static TicketHistory ofAssigneeChange(Ticket ticket, User before, User after, User changedBy) {
        return new TicketHistory(ticket, HistoryChangeType.ASSIGNEE,
                toLoginId(before), toLoginId(after), changedBy);
    }

    private static String toLoginId(User user) {
        return user == null ? null : user.getLoginId();
    }
}
