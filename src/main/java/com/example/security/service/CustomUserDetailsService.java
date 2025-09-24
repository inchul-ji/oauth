package com.example.security.service;

import com.example.repository.jpa.user.UserJpaRepository;
import com.example.security.converters.ProviderUserConverter;
import com.example.security.converters.ProviderUserRequest;
import com.example.security.model.PrincipalUser;
import com.example.security.model.ProviderUser;
import com.example.security.model.User;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private final UserJpaRepository userJpaRepository;
    private final UserService userService;
    private final ProviderUserConverter<ProviderUserRequest, ProviderUser> providerUserConverter;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        userJpaRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Not Found User: " + username));

        User user = User.builder()
                .id("1")
                .username("icji")
                .password("{noop}1234")
                .authorities(AuthorityUtils.createAuthorityList("ROLE_USER"))
                .email("icji@gmail.com")
                .build();

        ProviderUserRequest providerUserRequest = new ProviderUserRequest(user);
        ProviderUser providerUser = providerUserConverter.convert(providerUserRequest);

        userService.selfCertificate(providerUser);

        return new PrincipalUser(providerUser);
    }
}

