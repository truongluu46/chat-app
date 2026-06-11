package com.be.chat_app.mapper;

import com.be.chat_app.dto.MessageContentDTO;
import com.be.chat_app.entity.MessageContent;
import com.be.chat_app.entity.MessageRoom;
import com.be.chat_app.entity.User;
import com.be.chat_app.repository.MessageRoomRepository;
import com.be.chat_app.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class MessageContentMapper {

    private final MessageRoomRepository messageRoomRepository;
    private final UserRepository userRepository;

    public MessageContentDTO toMessageContentDTO(final MessageContent messageContent, final MessageContentDTO messageContentDTO) {
        messageContentDTO.setId(messageContent.getId());
        messageContentDTO.setContent(messageContent.getContent());
        messageContentDTO.setDateSent(messageContent.getDateSent());
        messageContentDTO.setMessageType(messageContent.getMessageType());
        messageContentDTO.setMessageRoomId(messageContent.getMessageRoom().getId());
        messageContentDTO.setSender(messageContent.getUser().getUsername());
        return messageContentDTO;
    }

    public MessageContent toMessageContent(final MessageContentDTO messageContentDTO, final MessageContent messageContent) {
        messageContent.setId(messageContentDTO.getId());
        messageContent.setContent(messageContentDTO.getContent());
        messageContent.setDateSent(messageContentDTO.getDateSent());
        messageContent.setMessageType(messageContentDTO.getMessageType());
        final MessageRoom messageRoom = messageContentDTO.getMessageRoomId() == null ? null : messageRoomRepository.findById(messageContentDTO.getMessageRoomId())
                .orElseThrow(() -> new EntityNotFoundException("Message room not found"));
        messageContent.setMessageRoom(messageRoom);
        final User user = messageContentDTO.getSender() == null ? null : userRepository.findByUsername(messageContentDTO.getSender())
                .orElseThrow(() -> new EntityNotFoundException("User not found"));
        messageContent.setUser(user);
        return messageContent;
    }
}
