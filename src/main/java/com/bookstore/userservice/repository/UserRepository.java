package com.bookstore.userservice.repository;

import com.bookstore.userservice.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
	@Query("""
			SELECT u FROM User u
			WHERE u.id = :id
			AND u.deletedAt IS NULL
			AND NOT EXISTS (SELECT r FROM u.roles r WHERE r.name = :roleName)
		""")
	Optional<User> findById(
		@Param("id") Long id,
		@Param("roleName") String roleName
	);
	
	Optional<User> findByEmail(String email);
	
	boolean existsByEmail(String email);
	
	@EntityGraph(attributePaths = {"roles"})
	@Query("""
		SELECT u
		FROM User u
		WHERE u.deletedAt IS NULL
		  AND(:search IS NULL OR :search = ''
		    OR LOWER(u.email) LIKE LOWER(CONCAT('%', :search, '%')))
		  AND NOT EXISTS (SELECT 1 FROM u.roles r2 WHERE r2.name = :excludedRole)""")
	Page<User> findUsers(
		@Param("search") String search,
		@Param("excludedRole") String excludedRole,
		Pageable pageable
	);
	
	Optional<User> findByVerificationToken(String verificationToken);
}
