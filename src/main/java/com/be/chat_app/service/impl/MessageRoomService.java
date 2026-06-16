package com.be.chat_app.service.impl;

import com.be.chat_app.dto.MessageRoomDTO;
import com.be.chat_app.entity.MessageContent;
import com.be.chat_app.entity.MessageRoom;
import com.be.chat_app.entity.MessageRoomMember;
import com.be.chat_app.entity.User;
import com.be.chat_app.mapper.MessageRoomMapper;
import com.be.chat_app.mapper.UserMapper;
import com.be.chat_app.repository.MessageRoomMemberRepository;
import com.be.chat_app.repository.MessageRoomRepository;
import com.be.chat_app.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MessageRoomService {
    private final MessageRoomMapper messageRoomMapper;
    private final MessageRoomRepository messageRoomRepository;
    private final UserRepository userRepository;



    public MessageRoomDTO findMessageRoomByMember (final List<String> members){
        return messageRoomRepository.findMessageRoomByMembers(members, members.size())
                .map(m -> messageRoomMapper.toMessageRoomDTO(m, new MessageRoomDTO()))
                .orElse(null);

    }

    @Transactional
    public MessageRoomDTO createMessageRoom(final List<String> members, String username){
        final User user = userRepository.findByUsername(username).orElseThrow(() -> new EntityNotFoundException("User not found with username:"));
        MessageRoom messageRoom = MessageRoom.builder()
                .name("")
                .isGroup(members.size() > 2)
                .createBy(user)
                .members(new ArrayList<>())
                .build();

       final List<User> users = userRepository.findAllByUsernameIn(members);

       users.forEach(u -> {
           final MessageRoomMember messageRoomMember = MessageRoomMember.builder()
                   .messageRoom(messageRoom)
                   .user(u)
                   .isAdmin(u.getUsername().equals(username))
                   .lastSeen(LocalDateTime.now())
                   .build();
           messageRoom.getMembers().add(messageRoomMember);
       });
        MessageContent messageContent = MessageContent.builder()
                .content("Welcome to the group!")
                .dateSent(LocalDateTime.now())
                .messageRoom(messageRoom)
                .user(user)
                .build();

        if(messageRoom.getMessageContents() == null){
            messageRoom.setMessageContents(new ArrayList<>());
        }
        messageRoom.getMessageContents().add(messageContent);

       MessageRoom savedMessageRoom = messageRoomRepository.save(messageRoom);

       return messageRoomMapper.toMessageRoomDTO(savedMessageRoom, new MessageRoomDTO());

    }

    public List<MessageRoomDTO> findMessageRoomAtLeastOneContent(final String username){
        return messageRoomRepository.findMessageRoomAtLeastOneContent(username)
                .stream()
                .map(m -> messageRoomMapper.toMessageRoomDTO(m, new MessageRoomDTO()))
                .toList();
    }
}
