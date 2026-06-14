package com.be.chat_app.mapper;

import com.be.chat_app.dto.UserDTO;
import com.be.chat_app.dto.request.UserRegistrationRequest;
import com.be.chat_app.dto.response.UserResponse;
import com.be.chat_app.entity.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {
    User toUser(UserRegistrationRequest request);

    UserResponse toUserResponse(User user);

    User toUser1(UserDTO userDTO);

    UserDTO toUserDTO(User user);
}
