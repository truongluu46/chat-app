package com.be.chat_app.service.impl;

import com.be.chat_app.dto.request.RoleRequest;
import com.be.chat_app.dto.response.RoleResponse;
import com.be.chat_app.entity.Role;
import com.be.chat_app.mapper.RoleMapper;
import com.be.chat_app.repository.RoleRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class RoleServiceImpl
{
    RoleRepository roleRepository;

    RoleMapper roleMapper;


    public RoleResponse createRole (RoleRequest roleRequest){
        Role role = roleMapper.toRole(roleRequest);
        Role savedRole = roleRepository.save(role);
        return roleMapper.toRoleResponse(savedRole);

//        Role role = new Role();
//        role.setName(roleRequest.getName());
//        role.setDescription(roleRequest.getDescription());
//        roleRepository.save(role);
//        return RoleResponse.builder().name(role.getName()).description(role.getDescription()).build();
    }

}
