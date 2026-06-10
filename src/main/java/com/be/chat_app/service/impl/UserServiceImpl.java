package com.be.chat_app.service.impl;

import com.be.chat_app.config.CloudinaryConfig;
import com.be.chat_app.dto.request.UserRegistrationRequest;
import com.be.chat_app.dto.response.BaseResponse;
import com.be.chat_app.dto.response.UploadImageResponse;
import com.be.chat_app.dto.response.UserResponse;
import com.be.chat_app.entity.User;
import com.be.chat_app.exceptions.AppException;
import com.be.chat_app.exceptions.EmptyFieldException;
import com.be.chat_app.exceptions.ErrorCode;
import com.be.chat_app.mapper.UserMapper;
import com.be.chat_app.repository.UserRepository;
import com.be.chat_app.service.UserService;
import com.be.chat_app.utility.PasswordValidator;
import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final Cloudinary cloudinary;
    private final UserMapper userMapper;

    public UserResponse createUser(UserRegistrationRequest request){
        User user = new User();
        user.setFirstname(request.getFirstName());
        user.setLastname(request.getLastName());
        user.setEmail(request.getEmail());

        user.setPassword(passwordEncoder.encode(request.getPassword()));

        user.setPhoneNumber(request.getPhoneNumber());
        user.setUsername(request.getUsername());
        user.setProfilePicture(request.getProfilePicture());
        user.setCreatedAt(LocalDateTime.now());

        User savedUser = userRepository.save(user);
        return new UserResponse(savedUser) ;
    }


    public List<User> getUsers(){
        //log.info("In method get user");
        return userRepository.findAll();
    }

    public UserResponse getUser(Long id){
       // log.info("In method get user by id");
        User user = userRepository.findById(id).orElseThrow(() -> new AppException(ErrorCode.USER_NOT_FOUND));
        return userMapper.toUserResponse(user);
    }

    @Override
    public BaseResponse registerUser(UserRegistrationRequest request) {

        validateUser(request);

        Optional<User> existedUsername = userRepository.findByUsername(request.getUsername());
        if (existedUsername.isPresent()){
            throw new AppException(ErrorCode.USER_EXISTED);
        }

        Optional<User> existedPhoneNumber = userRepository.findByPhoneNumber(request.getPhoneNumber());
        if(existedPhoneNumber.isPresent()){
            throw new AppException(ErrorCode.PHONENUMBER_EXISTED);
        }

        Optional<User> existedEmail = userRepository.findByEmail(request.getEmail());
        if(existedEmail.isPresent()){
            throw new AppException(ErrorCode.EMAIL_EXISTED);
        }

        if (!PasswordValidator.isValid(request.getPassword())){
            throw new AppException(ErrorCode.PASSWORD_INVALID);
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
    public UserResponse uploadUserAvatar(Long id, MultipartFile file){
        User user =userRepository.findById(id).orElseThrow(() -> new AppException(ErrorCode.USER_NOT_FOUND));
        UploadImageResponse uploadImageResponse = uploadAvatarImage(file);
        user.setProfilePicture(uploadImageResponse.getImageUrl());
        userRepository.save(user);
        return new UserResponse(user);
    }

    public UploadImageResponse uploadAvatarImage (MultipartFile file) {
        try {

            Map<String, Object> result =
                    cloudinary.uploader().upload(
                            file.getBytes(),
                            ObjectUtils.asMap(
                                    "folder", "avatars"
                            )
                    );

            return UploadImageResponse.builder()
                    .publicId(result.get("public_id").toString())
                    .imageUrl(result.get("secure_url").toString())
                    .build();

        } catch (IOException e) {
            throw new RuntimeException("Upload image failed", e);
        }
    }




}
