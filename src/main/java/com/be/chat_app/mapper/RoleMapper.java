package com.be.chat_app.mapper;

import com.be.chat_app.dto.request.RoleRequest;
import com.be.chat_app.dto.response.RoleResponse;
import com.be.chat_app.entity.Role;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface RoleMapper {
    Role toRole(RoleRequest roleRequest);

    RoleResponse toRoleResponse(Role role);
}
