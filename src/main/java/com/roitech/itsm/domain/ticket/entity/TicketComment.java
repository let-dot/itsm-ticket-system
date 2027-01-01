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

/** 티켓에 달리는 댓글 또는 처리 의견 */
@Getter
@Entity
@Table(name = "ticket_comments")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class TicketComment extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "ticket_id", nullable = false)
    private Ticket ticket;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "writer_id", nullable = false)
    private User writer;

    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.VARCHAR)
    @Column(name = "comment_type", nullable = false, length = 20)
    private CommentType commentType;

    @Column(name = "content", nullable = false, columnDefinition = "TEXT")
    private String content;

    private TicketComment(Ticket ticket, User writer, CommentType commentType, String content) {
        this.ticket = ticket;
        this.writer = writer;
        this.commentType = commentType;
        this.content = content;
    }

    public static TicketComment create(Ticket ticket, User writer, CommentType commentType, String content) {
        return new TicketComment(ticket, writer, commentType, content);
    }

    public void editContent(String content) {
        this.content = content;
    }
}
