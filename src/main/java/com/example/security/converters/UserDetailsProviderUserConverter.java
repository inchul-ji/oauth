package com.example.security.converters;

import com.example.security.enums.SocialType;
import com.example.security.model.ProviderUser;
import com.example.security.model.User;
import com.example.security.model.usernamepassword.UsernamePasswordUser;

public final class UserDetailsProviderUserConverter implements ProviderUserConverter<ProviderUserRequest, ProviderUser> {

    @Override
    public ProviderUser convert(ProviderUserRequest providerUserRequest) {

        if (providerUserRequest.user() == null) {
            return null;
        }

        User user = providerUserRequest.user();
        return UsernamePasswordUser.builder()
                .id(user.getId())
                .username(user.getUsername())
                .password(user.getPassword())
                .authorities(user.getAuthorities())
                .email(user.getEmail())
                .provider(SocialType.NONE)
                .build();
    }
}
