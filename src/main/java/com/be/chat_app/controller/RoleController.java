package com.be.chat_app.controller;

import com.be.chat_app.dto.request.RoleRequest;
import com.be.chat_app.dto.response.ApiResponse;
import com.be.chat_app.dto.response.RoleResponse;
import com.be.chat_app.service.impl.RoleServiceImpl;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/roles")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class RoleController {
    RoleServiceImpl roleService;

    @PostMapping
    public ApiResponse<RoleResponse> create(@RequestBody  RoleRequest roleRequest){
        ApiResponse<RoleResponse> apiResponse = new ApiResponse<>();
        apiResponse.setData(roleService.createRole(roleRequest));
        return apiResponse;
    }

}
