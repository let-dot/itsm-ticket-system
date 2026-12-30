package com.roitech.itsm.global.exception;

import lombok.Getter;

/**
 * 업무 규칙 위반을 알릴 때 Service에서 던지는 예외.
 * RuntimeException을 상속하므로 @Transactional 메서드에서 던지면 기본적으로 롤백된다.
 *
 * 메시지는 클라이언트에 그대로 전달되므로 민감 정보(비밀번호, SQL 등)를 넣지 않는다.
 */
@Getter
public class BusinessException extends RuntimeException {

    private final ErrorCode errorCode;

    // ErrorCode의 기본 메시지를 사용하는 경우
    public BusinessException(ErrorCode errorCode) {
        this(errorCode, errorCode.getMessage());
    }

    // 상황에 맞는 메시지를 직접 지정하는 경우
    public BusinessException(ErrorCode errorCode, String message) {
        super(message);
        this.errorCode = errorCode;
    }
}
