package com.bookstore.userservice.mapper;

import com.bookstore.userservice.dto.user.*;
import com.bookstore.userservice.entity.User;
import org.mapstruct.*;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface UserMapper {
	User toEntity(SignUpRequest signUpRequest);
	
	GetUserDto toUserDto(User user);
	
	@Mapping(target = "roles", expression = "java(user.getRoles().stream().map(r -> r.getName()).toList())")
	UserListProjection toUserListProjection(User user);
	
	SignUpResponse toSignUpDto(User user);
	
	UserAuthInfo toAuthDto(User user);
	
	@BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
	@Mapping(target = "id", ignore = true)
	@Mapping(target = "roles", ignore = true)
	void toEntity(UpdateUserDto updateUserDto, @MappingTarget User user);
}
