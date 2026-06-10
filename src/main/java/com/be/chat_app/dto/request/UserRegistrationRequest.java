package com.be.chat_app.dto.request;

import com.be.chat_app.entity.Role;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserRegistrationRequest {
    private String username;

    private String password;

    private String email;

    private String firstName;
    private String lastName;
    private String phoneNumber;
    private String profilePicture;
    private Role role;
}
