package com.be.chat_app.dto;

import com.be.chat_app.enums.UserStatus;
import lombok.Data;

@Data
public class UserDTO {
    private Long id;
    private String username;
    private String password;
    private UserStatus status;
    private String avatarUrl;
}
