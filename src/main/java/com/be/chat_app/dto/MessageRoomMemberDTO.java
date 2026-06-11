package com.be.chat_app.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class MessageRoomMemberDTO {
    private Long messageRoomId;
    private Long userId;
    private String username;
    private Boolean isAdmin;
    private LocalDateTime lastSeen;
    private LocalDateTime lastLogin;
}

