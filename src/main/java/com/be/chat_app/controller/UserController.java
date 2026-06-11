package com.be.chat_app.controller;

import com.be.chat_app.dto.request.UserRegistrationRequest;
import com.be.chat_app.dto.response.ApiResponse;
import com.be.chat_app.dto.response.UserResponse;
import com.be.chat_app.entity.User;
import com.be.chat_app.service.impl.UserServiceImpl;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequestMapping("/api/v1/users")
public class UserController {
    UserServiceImpl userService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    ApiResponse registerUser(@RequestBody UserRegistrationRequest request){
        ApiResponse<UserResponse> apiResponse = new ApiResponse<>();
        apiResponse.setData(userService.createUser(request));
        return apiResponse;
    }

    @PatchMapping("/avatar/{userId}")
    @ResponseStatus(HttpStatus.OK)
    ApiResponse<UserResponse> updateUserAvatar(@PathVariable("userId") Long userId, @RequestParam("avatar") MultipartFile file){
        ApiResponse<UserResponse> apiResponse = new ApiResponse<>();
        apiResponse.setData(userService.uploadUserAvatar(userId, file));
        return apiResponse;
    }

    @GetMapping
    ApiResponse<List<User>> getUsers(){
      //  var authentication = SecurityContextHolder.getContext().getAuthentication();

    //    log.info("Username: {}", authentication.getName());
    //    authentication.getAuthorities().forEach(grantedAuthority -> log.info(grantedAuthority.getAuthority()));

        return ApiResponse.<List<User>>builder()
                .data(userService.getUsers())
                .build();
    }

    @GetMapping("/{userId}")
    ApiResponse<UserResponse> getUser(@PathVariable("userId") Long userId)
    {
        ApiResponse<UserResponse> apiResponse = new ApiResponse<>();
        apiResponse.setData(userService.getUser(userId));
        return apiResponse;
    }

}
