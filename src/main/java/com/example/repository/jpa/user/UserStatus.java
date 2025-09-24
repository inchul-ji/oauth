package com.example.repository.jpa.user;


import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public enum UserStatus {
    PENDING("가입 진행 중(이메일/본인확인 미완료 등)"),
    ACTIVE("정상 사용 가능"),
    DORMANT("휴면 계정"),   // 휴면(정책상 전환된 경우만 저장; 단순 '오래 미접속'은 파생치로 계산)
    WITHDRAWN("탈퇴(터미널 상태)"),
    ; //

    private final String description;

    public boolean isTerminal() {
        return this == WITHDRAWN;
    }

    public boolean canLogin() {
        return this == ACTIVE || this == DORMANT;
    }
}
