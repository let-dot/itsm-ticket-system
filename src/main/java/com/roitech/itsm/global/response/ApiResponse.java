package com.roitech.itsm.global.response;

import com.roitech.itsm.global.exception.ErrorCode;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 모든 API가 공통으로 사용하는 응답 형식.
 * 생성자가 private이므로 success(...) / fail(...) 메서드로만 만들 수 있다.
 */
@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class ApiResponse<T> {

    private static final String SUCCESS_CODE = "SUCCESS";
    private static final String SUCCESS_MESSAGE = "요청이 정상적으로 처리되었습니다.";

    private final boolean success; // 요청 성공 여부
    private final String code;     // 결과 코드 (성공: "SUCCESS", 실패: ErrorCode 이름)
    private final String message;  // 사용자에게 보여줄 메시지
    private final T data;          // 응답 데이터 (없으면 null)

    // 성공: 돌려줄 데이터가 없는 경우
    public static ApiResponse<Void> success() {
        return new ApiResponse<>(true, SUCCESS_CODE, SUCCESS_MESSAGE, null);
    }

    // 성공: 돌려줄 데이터가 있는 경우
    public static <T> ApiResponse<T> success(T data) {
        return new ApiResponse<>(true, SUCCESS_CODE, SUCCESS_MESSAGE, data);
    }

    // 실패: ErrorCode의 기본 메시지를 사용하는 경우
    public static ApiResponse<Void> fail(ErrorCode errorCode) {
        return fail(errorCode, errorCode.getMessage());
    }

    // 실패: 메시지를 직접 지정하는 경우
    public static ApiResponse<Void> fail(ErrorCode errorCode, String message) {
        return fail(errorCode, message, null);
    }

    // 실패: 필드별 검증 오류처럼 상세 데이터를 함께 돌려주는 경우
    public static <T> ApiResponse<T> fail(ErrorCode errorCode, String message, T data) {
        return new ApiResponse<>(false, errorCode.name(), message, data);
    }
}
