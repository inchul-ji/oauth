package com.example.security.model.usernamepassword;

import com.example.security.enums.SocialType;
import com.example.security.model.ProviderUser;
import lombok.Builder;
import lombok.Data;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.oauth2.core.user.OAuth2User;

import java.util.List;
import java.util.Map;

@Data
@Builder
public class UsernamePasswordUser implements ProviderUser {

    private String registrationId;
    private String id;
    private String username;
    private String password;
    private String email;
    private boolean isCertificated;
    private SocialType provider;
    private List<? extends GrantedAuthority> authorities;

    @Override
    public String getPicture() {
        return null;
    }

    @Override
    public Map<String, Object> getAttributes() {
        return null;
    }

    @Override
    public OAuth2User getOAuth2User() {
        return null;
    }

    @Override
    public void setCertificated(boolean isCertificated) {
        this.isCertificated = isCertificated;
    }

}