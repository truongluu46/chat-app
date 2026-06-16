package com.be.chat_app.service.impl;

import com.be.chat_app.dto.UserDTO;
import com.be.chat_app.dto.request.UserRegistrationRequest;
import com.be.chat_app.dto.response.BaseResponse;
import com.be.chat_app.dto.response.UploadImageResponse;
import com.be.chat_app.dto.response.UserResponse;
import com.be.chat_app.entity.User;
import com.be.chat_app.enums.UserStatus;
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

    public UserDTO login(final UserDTO userDTO){
        final User user = userRepository.findByUsername(userDTO.getUsername())
                .orElseGet(() -> createUser(userDTO));

        validatePassword(userDTO, user.getPassword());

        return userMapper.toUserDTO(user);

    }

    private void validatePassword(UserDTO userDTO, String password) {
        if (!userDTO.getPassword().equals(password)){
            throw new AppException(ErrorCode.PASSWORD_INVALID);
        }
    }

    public User createUser(UserDTO userDTO){
        final User user = User.builder()
                .username(userDTO.getUsername())
                .password(userDTO.getPassword())
                .status(UserStatus.ONLINE)
                .lastLogin(LocalDateTime.now())
                .build();


        return userRepository.save(user);

    }

    public UserDTO connect(UserDTO userDTO){
        Optional<User> user = userRepository.findById(userDTO.getId());
        user.ifPresent(u -> {
            u.setStatus(UserStatus.ONLINE);
            u.setLastLogin(LocalDateTime.now());
            userRepository.save(u);
        });
        return user.map(u ->userMapper.toUserDTO(u)).orElse(null);
    }

    public List<UserDTO> getOnlineUsers(){
        return userRepository.findAllByStatus(UserStatus.ONLINE)
                .stream()
                .map(user -> userMapper.toUserDTO(user))
                .toList();

    }

    public UserDTO logout(Long id){
        Optional<User> user = userRepository.findById(id);
        user.ifPresent(u -> {
            u.setStatus(UserStatus.OFFLINE);
            u.setLastLogin(LocalDateTime.now());
            userRepository.save(u);
        });
        return user.map(u ->userMapper.toUserDTO(u)).orElse(null);
    }

    public List<UserDTO> searchUsersByUsername(String username){
        return userRepository.findAllByUsernameContainingIgnoreCase(username)
                .stream()
                .map(user -> userMapper.toUserDTO(user))
                .toList();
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
        user.setAvatarUrl(uploadImageResponse.getImageUrl());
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
