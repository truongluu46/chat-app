package com.be.chat_app.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "message_room_member")
@Setter
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@IdClass(MessageRoomMemberKey.class)
public class MessageRoomMember {
    @Id
    @ManyToOne
    @JoinColumn(name = "message_room_id")
    private MessageRoom messageRoom;

    @Id
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    private Boolean isAdmin;

    private LocalDateTime lastSeen;
}
