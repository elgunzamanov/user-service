package com.bookstore.userservice.entity;

import com.bookstore.userservice.entity.common.BaseEntity;
import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.annotation.CreatedDate;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "users")
@Getter
@Setter
@ToString(exclude = "roles")
@AllArgsConstructor
@NoArgsConstructor
public class User extends BaseEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private Long id;
	
	@Column(name = "first_name", length = 50, nullable = false)
	private String firstName;
	
	@Column(name = "last_name", length = 50, nullable = false)
	private String lastName;
	
	@Column(name = "email", length = 150, nullable = false, unique = true)
	private String email;
	
	@PrePersist @PreUpdate
	public void normalize() {
		if (email != null) {
			email = email.toLowerCase();
		}
	}
	
	@Column(name = "password_hash", nullable = false)
	private String passwordHash;
	
	@Column(name = "is_verified", nullable = false)
	private Boolean isVerified = false;
	
	@Column(name = "is_enabled", nullable = false)
	private Boolean isEnabled = true;
	
	@Column(name = "verification_token")
	private String verificationToken;
	
	@Column(name = "verification_token_expires_at")
	private LocalDateTime verificationTokenExpiresAt;
	
	@Column(name = "accept_terms", nullable = false)
	private Boolean acceptTerms = false;
	
	@CreatedDate
	@Column(name = "accept_terms_at", nullable = false, updatable = false)
	private LocalDateTime acceptTermsAt;
	
	@ManyToMany(fetch = FetchType.LAZY, cascade = CascadeType.PERSIST)
	@JoinTable(
		name = "users_roles",
		joinColumns = @JoinColumn(name = "user_id", referencedColumnName = "id"),
		inverseJoinColumns = @JoinColumn(name = "role_id", referencedColumnName = "id")
	)
	private Set<Role> roles = new HashSet<>();
}
