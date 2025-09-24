package com.example.security.model;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.oauth2.core.oidc.OidcIdToken;
import org.springframework.security.oauth2.core.oidc.OidcUserInfo;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.security.oauth2.core.user.OAuth2User;

import java.util.Collection;
import java.util.Map;

public record PrincipalUser(ProviderUser providerUser) implements UserDetails, OidcUser, OAuth2User {
    @Override
    public String getName() {
        return providerUser.getUsername();
    }

    @Override
    public Map<String, Object> getAttributes() {
        return providerUser.getAttributes();
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return providerUser.getAuthorities();
    }

    @Override
    public String getPassword() {
        return providerUser.getPassword();
    }

    @Override
    public String getUsername() {
        return providerUser.getUsername();
    }

    @Override
    public Map<String, Object> getClaims() {
        return null;
    }

    @Override
    public OidcUserInfo getUserInfo() {
        return null;
    }

    @Override
    public OidcIdToken getIdToken() {
        return null;
    }

    /**
     * 아래는 선택사항이다.
     * 굳이 할 필요없지만, 나는 하려고하는데 상황좀 보자.
     */

    // 회원탈퇴 및 영구정지 여부
    // false일 때: AccountExpiredException 발생 → 로그인 거부
    @Override
    public boolean isAccountNonExpired() {
        return UserDetails.super.isAccountNonExpired();
    }

    // 계정 잠김 여부
    // false일 때: LockedException 발생 → 로그인 거부.
    @Override
    public boolean isAccountNonLocked() {
        return UserDetails.super.isAccountNonLocked();
    }

    // 자격증명(주로 비밀번호) 만료 여부
    // false일 때: CredentialsExpiredException 발생 → 로그인 거부.
    @Override
    public boolean isCredentialsNonExpired() {
        return UserDetails.super.isCredentialsNonExpired();
    }

    // 사용 가능(활성) 상태
    // false일 때: DisabledException 발생 → 로그인 거부
    @Override
    public boolean isEnabled() {
        return UserDetails.super.isEnabled();
    }
}
