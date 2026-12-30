package com.roitech.itsm.global.entity;

import jakarta.persistence.Column;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

/**
 * 모든 핵심 엔티티가 상속받는 공통 부모 클래스.
 * - 감사 컬럼(created_at, updated_at, created_by, updated_by)을 JPA Auditing이 자동으로 채운다.
 * - Soft Delete용 del_yn 컬럼을 함께 관리한다. (물리 DELETE 금지)
 *
 * @MappedSuperclass: 이 클래스 자체는 테이블이 되지 않고, 상속한 엔티티의 테이블에 컬럼만 추가된다.
 */
@Getter
@MappedSuperclass
@EntityListeners(AuditingEntityListener.class)
public abstract class BaseEntity {

    @CreatedDate
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @LastModifiedDate
    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    @CreatedBy
    @Column(name = "created_by", nullable = false, updatable = false, length = 50)
    private String createdBy;

    @LastModifiedBy
    @Column(name = "updated_by", nullable = false, length = 50)
    private String updatedBy;

    // 삭제 여부: 'N' = 정상, 'Y' = 삭제됨. 기본 조회는 항상 del_yn = 'N' 조건을 붙인다.
    @Column(name = "del_yn", nullable = false, length = 1)
    private String delYn = "N";

    // Soft Delete: 실제 행을 지우지 않고 del_yn 값만 'Y'로 바꾼다.
    public void softDelete() {
        this.delYn = "Y";
    }

    public boolean isDeleted() {
        return "Y".equals(this.delYn);
    }
}
