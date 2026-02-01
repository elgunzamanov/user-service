package com.bookstore.authservice.mapper;

import com.bookstore.authservice.dto.UserDto;
import com.bookstore.authservice.entity.User;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface UserMapper {
	@Mapping(target = "id", ignore = true)
	User toEntity(UserDto userDto);
	
	UserDto toDto(User user);
	
	@BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
	@Mapping(target = "id", ignore = true)
	@Mapping(target = "roles", ignore = true)
	void toEntity(UserDto userDto, @MappingTarget User user);
}
