package com.bookstore.userservice.mapper;

import com.bookstore.userservice.dto.user.*;
import com.bookstore.userservice.entity.User;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface UserMapper {
	User toEntity(RegisterRequestDto registerRequestDto);
	
	GetUserDto toUserDto(User user);
	
	List<GetUserDto> toUserDtos(List<User> users);
	
	RegisterResponseDto toRegisterDto(User user);
	
	AuthUserDto toAuthDto(User user);
	
	@BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
	@Mapping(target = "id", ignore = true)
	@Mapping(target = "roles", ignore = true)
	void toEntity(UpdateUserDto updateUserDto, @MappingTarget User user);
}
