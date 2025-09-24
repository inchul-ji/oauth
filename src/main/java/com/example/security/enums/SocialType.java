package com.example.security.enums;

import lombok.Getter;

import java.util.Locale;

@Getter
public enum SocialType {

    GOOGLE("google"),
    APPLE("apple"),
    FACEBOOK("facebook"),
    NAVER("naver"),
    KAKAO("kakao"),

    NONE("none"),

    ;

    private final String socialName;

    private SocialType(String socialName) {
        this.socialName = socialName;
    }

    public static SocialType fromRegistrationId(String registrationId) {
        if (registrationId == null) {
            throw new IllegalArgumentException("registrationId is null");
        }
        String key = registrationId.trim().toLowerCase(Locale.ROOT);
        return switch (key) {
            case "google", "google-main", "google_oauth" -> GOOGLE;
            case "kakao" -> KAKAO;
            case "naver" -> NAVER;
//            case "github" -> GITHUB;
            case "apple" -> APPLE;
//            case "local" -> LOCAL;
            default -> throw new IllegalArgumentException("Unsupported provider: " + registrationId);
        };
    }
}
