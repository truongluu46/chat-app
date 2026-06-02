package com.be.chat_app.service;

import com.be.chat_app.dto.request.UserRegistrationRequest;
import com.be.chat_app.dto.response.BaseResponse;

public interface UserService {

    BaseResponse registerUser(UserRegistrationRequest request);
}
