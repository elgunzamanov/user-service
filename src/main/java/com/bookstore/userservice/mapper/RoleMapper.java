package com.bookstore.userservice.mapper;

import com.bookstore.userservice.dto.role.GetRoleDto;
import com.bookstore.userservice.entity.Role;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface RoleMapper {
	List<GetRoleDto> toRoleDtos(List<Role> roles);
}
