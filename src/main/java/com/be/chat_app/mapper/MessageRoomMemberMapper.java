package com.be.chat_app.mapper;

import com.be.chat_app.dto.MessageRoomMemberDTO;
import com.be.chat_app.entity.MessageRoom;
import com.be.chat_app.entity.MessageRoomMember;
import com.be.chat_app.entity.User;
import com.be.chat_app.repository.MessageRoomRepository;
import com.be.chat_app.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class MessageRoomMemberMapper {

    private final MessageRoomRepository messageRoomRepository;
    private final UserRepository userRepository;

    public MessageRoomMemberDTO toMessageRoomMemberDTO(final MessageRoomMember messageRoomMember, final MessageRoomMemberDTO messageRoomMemberDTO) {
        messageRoomMemberDTO.setMessageRoomId(messageRoomMember.getMessageRoom().getId());
        messageRoomMemberDTO.setUserId(messageRoomMember.getUser().getId());
        messageRoomMemberDTO.setUsername(messageRoomMember.getUser().getUsername());
        messageRoomMemberDTO.setIsAdmin(messageRoomMember.getIsAdmin());
        messageRoomMemberDTO.setLastSeen(messageRoomMember.getLastSeen());
        messageRoomMemberDTO.setLastLogin(messageRoomMember.getUser().getLastLogin());
        return messageRoomMemberDTO;
    }

    public MessageRoomMember toEntity( final MessageRoomMemberDTO messageRoomMemberDTO,final MessageRoomMember messageRoomMember){
        final MessageRoom messageRoom = messageRoomMemberDTO.getMessageRoomId() == null
                ? null : messageRoomRepository.findById(messageRoomMemberDTO.getMessageRoomId())
                .orElseThrow(()-> new EntityNotFoundException("Message room not found"));
        final User user = messageRoomMemberDTO.getUsername() == null
                ? null : userRepository.findByUsername(messageRoomMemberDTO.getUsername())
                .orElseThrow(()-> new EntityNotFoundException("User not found"));
        messageRoomMember.setMessageRoom(messageRoom);
        messageRoomMember.setUser(user);
        messageRoomMember.setIsAdmin(messageRoomMemberDTO.getIsAdmin());
        messageRoomMember.setLastSeen(messageRoomMemberDTO.getLastSeen());
        return messageRoomMember;
    }
}
