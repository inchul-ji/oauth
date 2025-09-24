package com.example.repository.jpa.oauthacount;

import com.example.security.enums.SocialType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface OAuthAccountJpaRepository extends JpaRepository<OAuthAccount, Long> {
    Optional<OAuthAccount> findBySocialTypeAndProviderUserId(SocialType provider, String providerUserId);
}
