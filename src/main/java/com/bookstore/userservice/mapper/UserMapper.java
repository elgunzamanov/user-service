package com.bookstore.userservice.mapper;

import com.bookstore.userservice.dto.AuthUserDto;
import com.bookstore.userservice.dto.UserDto;
import com.bookstore.userservice.entity.User;
import org.mapstruct.*;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface UserMapper {
	UserDto toDto(User user);
	
	AuthUserDto toAuthDto(User user);
	
	@BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
	@Mapping(target = "id", ignore = true)
	@Mapping(target = "roles", ignore = true)
	void toEntity(UserDto userDto, @MappingTarget User user);
}
