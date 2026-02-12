package com.bookstore.userservice.service;

import com.bookstore.userservice.dto.auth.VerificationToken;
import com.bookstore.userservice.dto.common.PaginatedResponse;
import com.bookstore.userservice.dto.user.*;
import com.bookstore.userservice.exception.InvalidVerificationToken;
import com.bookstore.userservice.exception.NotAcceptedTermsException;
import com.bookstore.userservice.exception.UserAlreadyExistsException;
import com.bookstore.userservice.exception.UserNotFoundException;
import com.bookstore.userservice.exception.RoleNotFoundException;

/**
 * Service interface for managing users.
 * Provides methods for creating, retrieving, updating, deleting users,
 * handling authentication details, and managing email verification.
 */
public interface UserService {
	
	/**
	 * Creates a new user with the provided sign-up information.
	 *
	 * @param signUpRequest the DTO containing user sign-up details
	 * @return a SignUpResponse representing the newly created user
	 * @throws NotAcceptedTermsException   if the user did not accept terms
	 * @throws UserAlreadyExistsException  if the email is already registered
	 * @throws RoleNotFoundException       if the default user role is not found
	 */
	SignUpResponse createUser(SignUpRequest signUpRequest);
	
	/**
	 * Retrieves a user by their unique ID.
	 *
	 * @param id the ID of the user
	 * @return a GetUserDto containing user details
	 * @throws UserNotFoundException if the user does not exist
	 */
	GetUserDto getUser(Long id);
	
	/**
	 * Retrieves a paginated list of users with optional search filtering.
	 *
	 * @param currentPage the page number (starting from 1)
	 * @param pageSize    the number of users per page
	 * @param search      an optional search string to filter users
	 * @return a PaginatedResponse containing a list of UserListProjection and pagination info
	 */
	PaginatedResponse<UserListProjection> getUsers(Integer currentPage, Integer pageSize, String search);
	
	/**
	 * Retrieves authentication information for a user by email.
	 *
	 * @param email the email of the user
	 * @return a UserAuthInfo containing authentication details
	 * @throws UserNotFoundException if the user does not exist
	 */
	UserAuthInfo getUser(String email);
	
	/**
	 * Updates the verification token and expiration for a user.
	 *
	 * @param verificationToken the verification token object
	 * @throws UserNotFoundException if the user does not exist
	 */
	void updateVerificationToken(VerificationToken verificationToken);
	
	/**
	 * Retrieves a user by their verification token.
	 *
	 * @param verificationToken the token used for email verification
	 * @return a SignUpResponse representing the user
	 * @throws InvalidVerificationToken if the token is invalid or expired
	 */
	SignUpResponse getUserByVerificationToken(String verificationToken);
	
	/**
	 * Marks a user's email as verified.
	 *
	 * @param email the email of the user to mark as verified
	 * @throws UserNotFoundException if the user does not exist
	 */
	void markUserAsVerified(String email);
	
	/**
	 * Updates an existing user's details.
	 *
	 * @param id            the ID of the user to update
	 * @param updateUserDto the DTO containing updated user information
	 * @throws UserNotFoundException if the user does not exist
	 * @throws RoleNotFoundException if any specified roles do not exist
	 */
	void updateUser(Long id, UpdateUserDto updateUserDto);
	
	/**
	 * Marks a user as deleted by their unique ID.
	 *
	 * @param id the ID of the user to delete
	 * @throws UserNotFoundException if the user does not exist
	 */
	void deleteUser(Long id);
}
