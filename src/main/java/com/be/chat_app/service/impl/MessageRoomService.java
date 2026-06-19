package com.be.chat_app.service.impl;

import com.be.chat_app.dto.MessageContentDTO;
import com.be.chat_app.dto.MessageRoomDTO;
import com.be.chat_app.dto.MessageRoomMemberDTO;
import com.be.chat_app.entity.MessageContent;
import com.be.chat_app.entity.MessageRoom;
import com.be.chat_app.entity.MessageRoomMember;
import com.be.chat_app.entity.User;
import com.be.chat_app.mapper.MessageRoomMapper;
import com.be.chat_app.repository.MessageRoomMemberRepository;
import com.be.chat_app.repository.MessageRoomRepository;
import com.be.chat_app.repository.UserRepository;
import com.be.chat_app.service.MessageContentService;
import com.be.chat_app.service.MessageRoomMemberService;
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
    private final MessageContentService messageContentService;
    private final MessageRoomMemberService messageRoomMemberService;
    private final MessageRoomMemberRepository messageRoomMemberRepository;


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
                .isGroup(members.size() > 1)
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


       MessageRoom savedMessageRoom = messageRoomRepository.save(messageRoom);

       return messageRoomMapper.toMessageRoomDTO(savedMessageRoom, new MessageRoomDTO());

    }

    public List<MessageRoomDTO> findMessageRoomAtLeastOneContent(final Long messageRoomId,final String username){
        User user = userRepository.findByUsername(username).orElseThrow(() -> new EntityNotFoundException("User not found with username:"));
        return messageRoomRepository.findMessageRoomAtLeastOneContent(username)
                .stream()
                .map(m -> {
                    final MessageRoomDTO messageRoomDTO = messageRoomMapper.toMessageRoomDTO(m, new MessageRoomDTO());
                    messageRoomDTO.setUnseenCount(messageContentService.countUnseenMessage(messageRoomId, user.getId()));
                    final MessageContentDTO lastMessage = messageContentService.getLastMessage(m.getId());
                    messageRoomDTO.setLastMessage(lastMessage);
                    final List<MessageRoomMemberDTO> members = messageRoomMemberService.findByMessageRoomId(m.getId());
                    messageRoomDTO.setMembers(members);
                    return messageRoomDTO;
                })
                .toList();
    }
}
