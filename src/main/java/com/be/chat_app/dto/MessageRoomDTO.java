package com.be.chat_app.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class MessageRoomDTO {
    private Long id;
    private String name;

    private Boolean isGroup;

    private LocalDateTime createdAt;
    private Long createBy;


}
