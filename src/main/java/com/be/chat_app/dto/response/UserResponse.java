package com.be.chat_app.dto.response;

import com.be.chat_app.entity.ActiveSession;
import com.be.chat_app.entity.Role;
import com.be.chat_app.entity.User;
import com.be.chat_app.enums.UserStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserResponse {
    private Long id;

    private String email;

    private String avatarUrl;

    private String username;

    private String phoneNumber;

    private Role role;

    private UserStatus userStatus;

    private LocalDateTime lastLogin = LocalDateTime.now();


  //  private boolean isEnabled = true;

    private LocalDateTime createdAt;

    public UserResponse(User user) {
        this.id = user.getId();
        this.email = user.getEmail();
        this.username = user.getUsername();
        this.phoneNumber = user.getPhoneNumber();
        this.role = user.getRole();
        this.createdAt = user.getCreatedAt();
    }
}
