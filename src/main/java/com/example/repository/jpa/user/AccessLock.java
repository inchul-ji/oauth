package com.example.repository.jpa.user;

import lombok.RequiredArgsConstructor;

import java.util.List;

@RequiredArgsConstructor
public enum AccessLock {
    NONE("제약 없음"),

    TEMPORARY_SUSPENSION("기간 정지(예: 7일)"),
    PERMANENT_SUSPENSION("영구 정지"),
    ACCOUNT_LOCKED("연속 실패로 잠김"),
    MFA_SETUP_REQUIRED("MFA 설정 필요"),
    PASSWORD_RESET_REQUIRED("비밀번호 변경 요구"),
    LEGAL_HOLD("법적 보존/정지"),

//    READ_ONLY("읽기만 허용, 쓰기 차단"),
    ;

    private final String description;

    public boolean isLock() {
        List<AccessLock> locks = List.of(
                TEMPORARY_SUSPENSION,
                PERMANENT_SUSPENSION,
                ACCOUNT_LOCKED,
                MFA_SETUP_REQUIRED,
                PASSWORD_RESET_REQUIRED,
                LEGAL_HOLD
        );
        return locks.contains(this);
    }
}



