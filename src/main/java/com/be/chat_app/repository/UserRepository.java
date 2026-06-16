package com.be.chat_app.repository;

import com.be.chat_app.entity.User;
import com.be.chat_app.enums.UserStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);

    Optional<User> findByPhoneNumber(String phoneNumber);

    Optional<User> findByEmail(String email);

    List<User> findAllByStatus(UserStatus status);

    List<User> findAllByUsernameContainingIgnoreCase(String username);

    List<User> findAllByUsernameIn(List<String> members);
}
