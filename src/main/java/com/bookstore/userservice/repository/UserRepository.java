package com.bookstore.userservice.repository;

import com.bookstore.userservice.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
	@Query("SELECT u FROM User u JOIN u.roles r WHERE u.id = :id AND r.name <> :roleName AND u.deletedAt IS NULL")
	Optional<User> findByIdAndRoleNotAdminAndDeletedAtIsNull(
		@Param("id") Long id,
		@Param("roleName") String roleName
	);
	
	Optional<User> findByEmail(String email);
	
	boolean existsByEmail(String email);
	
	@Query("""
    SELECT u
    FROM User u
    WHERE u.deletedAt IS NULL
      AND (:email IS NULL OR :email = '' OR u.email = :email)
      AND NOT EXISTS (
          SELECT 1 FROM u.roles r WHERE r.name = :excludedRole
      )
    ORDER BY u.createdAt DESC""")
	Page<User> findNonAdminUsers(
		@Param("email") String email,
		@Param("excludedRole") String excludedRole,
		Pageable pageable
	);
	
	Optional<User> findByVerificationToken(String verificationToken);
}
