package com.be.chat_app.dto.response;

import com.be.chat_app.entity.ActiveSession;
import com.be.chat_app.entity.Role;
import com.be.chat_app.entity.User;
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

    private String firstname;

    private String lastname;

    private String email;


    private String profilePicture;

    private String username;

    private String phoneNumber;

    private Role role;


  //  private boolean isEnabled = true;

    private LocalDateTime createdAt;

    public UserResponse(User user) {
        this.id = user.getId();
        this.firstname = user.getFirstname();
        this.lastname = user.getLastname();
        this.email = user.getEmail();
        this.profilePicture = user.getProfilePicture();
        this.username = user.getUsername();
        this.phoneNumber = user.getPhoneNumber();
        this.role = user.getRole();
        this.createdAt = user.getCreatedAt();
    }
}
