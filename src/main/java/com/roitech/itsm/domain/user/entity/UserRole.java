package com.roitech.itsm.domain.user.entity;

/** 사용자 권한 */
public enum UserRole {
    USER,      // 일반 사용자 (티켓 요청)
    ENGINEER,  // 엔지니어 (티켓 처리)
    ADMIN      // 관리자
}
