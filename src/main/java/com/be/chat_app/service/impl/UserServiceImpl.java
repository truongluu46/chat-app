package com.be.chat_app.service.impl;

import com.be.chat_app.dto.request.UserRegistrationRequest;
import com.be.chat_app.dto.response.BaseResponse;
import com.be.chat_app.entity.User;
import com.be.chat_app.exceptions.EmptyFieldException;
import com.be.chat_app.repository.UserRepository;
import com.be.chat_app.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    public BaseResponse registerUser(UserRegistrationRequest request) {

        validateUser(request);

        Optional<User> existedUsername = userRepository.findByUsername(request.getUsername());

        if (existedUsername.isPresent()){
            throw new EmptyFieldException("Username already exists", HttpStatus.BAD_REQUEST);
        }



        return null;
    }

    private void validateUser(UserRegistrationRequest request) {
        if (request.getFirstName() == null){
            throw new EmptyFieldException("First name is required", HttpStatus.BAD_REQUEST);

    }

        if (request.getLastName() == null){
             throw new EmptyFieldException("Last name is required", HttpStatus.BAD_REQUEST);
        }

        if (request.getEmail() == null){
            throw new EmptyFieldException("Email is required", HttpStatus.BAD_REQUEST);
        }

        if (request.getPassword() == null){
            throw new EmptyFieldException("Password is required", HttpStatus.BAD_REQUEST);
        }

        if (request.getPhoneNumber() == null){
            throw new EmptyFieldException("Phone number is required", HttpStatus.BAD_REQUEST);
        }

        if (request.getUsername() == null){
            throw new EmptyFieldException("Username is required", HttpStatus.BAD_REQUEST);
        }
    }
}
