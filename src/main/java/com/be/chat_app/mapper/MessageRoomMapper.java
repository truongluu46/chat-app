package com.be.chat_app.mapper;

import com.be.chat_app.dto.MessageRoomDTO;
import com.be.chat_app.entity.MessageRoom;
import com.be.chat_app.entity.User;
import com.be.chat_app.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class MessageRoomMapper {
    private final UserRepository userRepository;

    public MessageRoomDTO toMessageRoomDTO(final MessageRoom messageRoom, final MessageRoomDTO messageRoomDTO) {
        messageRoomDTO.setId(messageRoom.getId());
        messageRoomDTO.setName(messageRoom.getName());
        messageRoomDTO.setIsGroup(messageRoom.getIsGroup());
        messageRoomDTO.setCreatedAt(messageRoom.getCreatedAt());
        messageRoomDTO.setCreateBy(messageRoom.getCreateBy().getId());

        return messageRoomDTO;
    }

    public MessageRoom toMessageRoom(final MessageRoomDTO messageRoomDTO, final MessageRoom messageRoom) {
        messageRoom.setId(messageRoomDTO.getId());
        messageRoom.setName(messageRoomDTO.getName());
        messageRoomDTO.setIsGroup(messageRoom.getIsGroup());
        messageRoom.setCreatedAt(messageRoomDTO.getCreatedAt());
        final User createBy = messageRoomDTO.getCreateBy() == null ? null : userRepository.findById(messageRoomDTO.getCreateBy())
                .orElseThrow(()-> new EntityNotFoundException("User not found"));
        messageRoom.setCreateBy(createBy);
        return messageRoom;
    }

}
