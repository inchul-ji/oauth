package com.example.security.service;

import com.example.repository.jpa.user.UserEntity;
import com.example.repository.jpa.user.UserJpaRepository;
import com.example.security.model.ProviderUser;
import lombok.RequiredArgsConstructor;
import org.springframework.security.oauth2.client.registration.ClientRegistration;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserRequest;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserJpaRepository userJpaRepository;

    public void selfCertificate(ProviderUser providerUser) {
//        userJpaRepository.findByUsername(providerUser.getId()).orElseThrow(() -> new IllegalArgumentException(""));
        boolean bool = providerUser.getProvider().equals("none") || providerUser.getProvider().equals("naver");
        providerUser.setCertificated(bool);
    }

    public void register(ProviderUser providerUser, OAuth2UserRequest userRequest) {
        Optional<UserEntity> userEntityOption = userJpaRepository.findByUsername(providerUser.getUsername());

        if (userEntityOption.isEmpty()) {
            UserEntity userEntity = UserEntity.builder()
                    .username(providerUser.getUsername())
                    .password(providerUser.getPassword())
                    .email(providerUser.getEmail())
                    .build();

            userJpaRepository.save(userEntity);
        }
        ClientRegistration clientRegistration = userRequest.getClientRegistration();

//                User user = User.builder().registrationId(registrationId)
//                .id(providerUser.getId())
//                .username(providerUser.getUsername())
//                .password(providerUser.getPassword())
//                .authorities(providerUser.getAuthorities())
//                .provider(providerUser.getProvider())
//                .email(providerUser.getEmail())
//                .picture(providerUser.getPicture())
//                .build();


    }

}
