package com.be.chat_app.dto;

import com.be.chat_app.enums.MessageType;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class MessageContentDTO {
    private Long id;
    private String content;
    private LocalDateTime dateSent;
    private MessageType messageType;
    private Long messageRoomId;
    private String sender;

    private Long senderId;

}
