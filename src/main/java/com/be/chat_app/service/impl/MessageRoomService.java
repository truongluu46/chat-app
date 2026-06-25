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
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class MessageRoomService {
    private final MessageRoomMapper messageRoomMapper;
    private final MessageRoomRepository messageRoomRepository;
    private final UserRepository userRepository;
    private final MessageContentService messageContentService;
    private final MessageRoomMemberService messageRoomMemberService;
    private final MessageRoomMemberRepository messageRoomMemberRepository;


    public MessageRoomDTO findMessageRoomByMembers(final List<String> members) {
        return messageRoomRepository.findMessageRoomByMembers(members, members.size())
                .map(m -> {
                    final MessageRoomDTO roomDTO = messageRoomMapper.toMessageRoomDTO(m, new MessageRoomDTO());
                    final List<MessageRoomMemberDTO> membersOfRoom = messageRoomMemberService.findByMessageRoomId(roomDTO.getId());
                    roomDTO.setMembers(membersOfRoom);
                    return roomDTO;
                }).orElse(null);

    }

    @Transactional
    public MessageRoomDTO createMessageRoom(final List<String> members, String username) {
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

//                //temp
//        MessageContent messageContent = MessageContent.builder()
//                .content("Welcome")
//                .dateSent(LocalDateTime.now())
//                .messageRoom(messageRoom)
//                .user(user)
//                .build();
//
//        if(messageRoom.getMessageContents() == null) {
//            messageRoom.setMessageContents(new ArrayList<>());
//        }
//        messageRoom.getMessageContents().add(messageContent);


       MessageRoom savedMessageRoom = messageRoomRepository.save(messageRoom);
        final MessageRoomDTO roomDTO = messageRoomMapper.toMessageRoomDTO(savedMessageRoom, new MessageRoomDTO());
        final List<MessageRoomMemberDTO> membersOfRoom = messageRoomMemberService.findByMessageRoomId(roomDTO.getId());
        roomDTO.setMembers(membersOfRoom);


       return roomDTO;

    }

    public List<MessageRoomDTO> findMessageRoomAtLeastOneContent(final String username){
        User user = userRepository.findByUsername(username).orElseThrow(() -> new EntityNotFoundException("User not found with username:"));
        return messageRoomRepository.findMessageRoomAtLeastOneContent(username)
                .stream()
                .map(m -> {
                    final MessageRoomDTO messageRoomDTO = messageRoomMapper.toMessageRoomDTO(m, new MessageRoomDTO());
                    messageRoomDTO.setUnseenCount(messageContentService.countUnseenMessage(messageRoomDTO.getId(), user.getId()));
                    final MessageContentDTO lastMessage = messageContentService.getLastMessage(messageRoomDTO.getId());
                    messageRoomDTO.setLastMessage(lastMessage);
                    final List<MessageRoomMemberDTO> members = messageRoomMemberService.findByMessageRoomId(messageRoomDTO.getId());
                    messageRoomDTO.setMembers(members);
                    return messageRoomDTO;
                })
                .toList();
    }

    public MessageRoomDTO findByRoomId(final Long roomId){
        return messageRoomRepository.findById(roomId)
                .map(room -> {
                    final MessageRoomDTO messageRoomDTO = messageRoomMapper.toMessageRoomDTO(room, new MessageRoomDTO());
                    log.info("Room members: {}", messageRoomDTO.getMembers());
                    final List<MessageRoomMemberDTO> members = messageRoomMemberService.findByMessageRoomId(room.getId());
                    messageRoomDTO.setMembers(members);
                    return messageRoomDTO;
                })
                .orElse(null)
                ;
    }

    public MessageRoomDTO updateChatRoomName(Long roomId, String name){
        MessageRoom messageRoom = messageRoomRepository.findById(roomId).orElseThrow(()-> new EntityNotFoundException("Message room not found"));
        messageRoom.setName(name);
        return messageRoomMapper.toMessageRoomDTO(messageRoomRepository.save(messageRoom), new MessageRoomDTO());
    }
}
