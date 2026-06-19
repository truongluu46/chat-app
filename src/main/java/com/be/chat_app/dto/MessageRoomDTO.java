package com.be.chat_app.dto;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class MessageRoomDTO {
    private Long id;
    private String name;

    private Boolean isGroup;

    private LocalDateTime createdAt;
    private Long createBy;

    private MessageContentDTO lastMessage;

    private List<MessageRoomMemberDTO> members;

    private Long unseenCount;

}
