package com.example.repository.jpa.oauthacount;

import com.example.repository.jpa.BaseEntity;
import com.example.security.enums.SocialType;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "oauth_accounts",
        uniqueConstraints = @UniqueConstraint(name = "uq_provider_pid", columnNames = {"provider", "provider_user_id"}))
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OAuthAccount extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "user_id", nullable = false)
    private Long userId;

    @Column(name = "email", nullable = false, length = 128)
    private String email;

    @Column(name = "username", nullable = false)
    private String username;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 16)
    private SocialType socialType;

    @Column(name = "provider_user_id", nullable = false, length = 128)
    private String providerUserId;



}
