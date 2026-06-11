package com.be.chat_app.entity;

import lombok.Data;

import java.io.Serializable;

@Data
public class MessageRoomMemberKey implements Serializable {
    private User user;
    private MessageRoom messageRoom;

}
