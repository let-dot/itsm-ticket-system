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
 * 유지보수/장애 처리 요청 티켓.
 * 상태나 담당자를 바꿀 때는 Service의 같은 트랜잭션에서 TicketHistory도 함께 저장해야 한다.
 */
@Getter
@Entity
@Table(name = "tickets")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Ticket extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "title", nullable = false, length = 200)
    private String title;

    @Column(name = "content", nullable = false, columnDefinition = "TEXT")
    private String content;

    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.VARCHAR)
    @Column(name = "status", nullable = false, length = 20)
    private TicketStatus status;

    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.VARCHAR)
    @Column(name = "priority", nullable = false, length = 20)
    private TicketPriority priority;

    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.VARCHAR)
    @Column(name = "category", nullable = false, length = 20)
    private TicketCategory category;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "requester_id", nullable = false)
    private User requester;

    // 담당자가 배정되기 전에는 null이다.
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "assignee_id")
    private User assignee;

    private Ticket(String title, String content, TicketPriority priority, TicketCategory category, User requester) {
        this.title = title;
        this.content = content;
        this.priority = priority;
        this.category = category;
        this.requester = requester;
        this.status = TicketStatus.OPEN;
    }

    // 새 티켓은 항상 접수(OPEN) 상태, 담당자 미배정으로 시작한다.
    public static Ticket create(String title, String content, TicketPriority priority,
                                TicketCategory category, User requester) {
        return new Ticket(title, content, priority, category, requester);
    }

    public void changeStatus(TicketStatus status) {
        this.status = status;
    }

    public void assignTo(User assignee) {
        this.assignee = assignee;
    }
}
