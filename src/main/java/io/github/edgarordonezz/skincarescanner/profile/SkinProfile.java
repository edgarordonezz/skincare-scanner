package io.github.edgarordonezz.skincarescanner.profile;

import io.github.edgarordonezz.skincarescanner.users.Users;
import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.Instant;

@Entity
@Table(name = "skin_profiles")
public class SkinProfile {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private Users user;

    @Enumerated(EnumType.STRING)
    @Column(name = "skin_type", nullable = false, length = 20)
    private SkinType skinType;

    private String concerns;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;

    protected SkinProfile() {}

    public SkinProfile(Users user, SkinType skinType, String concerns) {
        this.user = user;
        this.skinType = skinType;
        this.concerns = concerns;
    }

    public Long getId() {
        return id;
    }

    public Users getUser() {
        return user;
    }

    public SkinType getSkinType() {
        return skinType;
    }

    public String getConcerns() {
        return concerns;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }
}
