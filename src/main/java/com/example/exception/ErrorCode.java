package com.example.exception;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Getter;

@Getter
@JsonFormat(shape = JsonFormat.Shape.OBJECT)
public enum ErrorCode {

    // Common
    REQUIRE_LOGIN           (401, "DT000", "Login is required"), // 로그인 정보가 불충분한 경우
    INVALID_INPUT_VALUE     (400, "DT001", " Invalid Input Value"),
    METHOD_NOT_ALLOWED      (405, "DT002", " Invalid Input Value"),
    ENTITY_NOT_FOUND        (400, "DT003", " Entity Not Found"),
    INTERNAL_SERVER_ERROR   (500, "DT004", "Server Error"),
    INVALID_TYPE_VALUE      (400, "DT005", " Invalid Type Value"),
    HANDLE_ACCESS_DENIED    (403, "DT006", "Access is Denied"),
    HANDLE_UNAUTHORIZED     (401, "DT007", "unAuthorized"),
    NOT_FOUND               (404, "DT008", "Resource Not Found"),
    INVALID_INPUT_DUPLICATE (400, "DT009", "Input data duplicate"), // 중복된 데이터가 들어온 경우,
    PASSWORD_MISMATCH       (400, "DT010","Password mismatch"), // 비밀번호 불일치
    VALUES_NOT_EQUAL        (400, "DT011", "Values are not equal"), // 값이 동일하지 않다.
//    USB_FIDO_NOT_EXIST      (404,"DT012", "USB fido not exist"), // USB FIDO 정보가 없다.
//    OTP_NOT_EXIST           (404,"DT013", "OTP not exist"), // OTP 정보가 없다.
    FAILED_SEND_MAIL        (500,"DT012", "Failed send mail"), // 메일 발송 실패
    USER_NOT_EXIST          (404,"DT013", "User not exist"), // 유저가 없다.
    EMAIL_NOT_EXIST         (404,"DT014", "Email not exist"), // 이메일 주소가 없다.
    INVALID_DATA            (400,"DT015", "Token invalid key"), // 토큰이 유효하지 않다.
    FAILED_TOKEN_GENERATE   (500,"DT016", "Token generation failed"), // 토큰 생성 실패
    FAILED_REDIS_GENERATE   (500,"DT017", "Redis Data generation failed"), // 레디스에 저장 실패
    FAILED_JOIN_APPROVAL   (500,"DT018", "failed join approval"), // 회원가입 승인 실패

    ;


    private int status;
    private final String code;
    private final String message;

    ErrorCode(int status, String code, String message) {
        this.status = status;
        this.code = code;
        this.message = message;
    }
}
