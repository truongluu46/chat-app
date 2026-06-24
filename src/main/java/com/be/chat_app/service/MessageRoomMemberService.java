package com.be.chat_app.service;

import com.be.chat_app.dto.MessageRoomDTO;
import com.be.chat_app.dto.MessageRoomMemberDTO;
import com.be.chat_app.entity.MessageRoomMember;
import com.be.chat_app.entity.User;
import com.be.chat_app.mapper.MessageRoomMemberMapper;
import com.be.chat_app.repository.MessageRoomMemberRepository;
import com.be.chat_app.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class MessageRoomMemberService {
    private final MessageRoomMemberMapper messageRoomMemberMapper;
    private final MessageRoomMemberRepository messageRoomMemberRepository;
    private final UserRepository userRepository;

    public List<MessageRoomMemberDTO> findByMessageRoomId(Long messageRoomId){
        return messageRoomMemberRepository.findByMessageRoomId(messageRoomId)
                .stream()
                .map(m -> messageRoomMemberMapper.toMessageRoomMemberDTO(m, new MessageRoomMemberDTO()))
                .toList();
    }

    public MessageRoomMemberDTO updateLastSeen(Long messageRoomId, Long memberId ){

        final MessageRoomMember member = messageRoomMemberRepository.findByMessageRoomIdAndUserId(messageRoomId, memberId);
        member.setLastSeen(LocalDateTime.now());
        return messageRoomMemberMapper.toMessageRoomMemberDTO(messageRoomMemberRepository.save(member),new MessageRoomMemberDTO());

    }

    public List<MessageRoomMemberDTO> addMembers(Long messageRoomId, List<MessageRoomMemberDTO> memberDTOs){
        final List<MessageRoomMember> members = memberDTOs.stream()
                .map(dto -> {
                    dto.setMessageRoomId(messageRoomId);
                   return  messageRoomMemberMapper.toEntity(dto, new MessageRoomMember());
                }).toList();

        messageRoomMemberRepository.saveAll(members);

        return members.stream()
                .map(member -> messageRoomMemberMapper.toMessageRoomMemberDTO(member, new MessageRoomMemberDTO()))
                .collect(Collectors.toList());
    }

    public Boolean removeMember(Long messageRoomId, Long memberId){
        MessageRoomMember member = messageRoomMemberRepository.findByMessageRoomIdAndUserId(messageRoomId, memberId);
        messageRoomMemberRepository.delete(member);
        log.info("Member deleted: {}", member);
        return true;
    }

    public MessageRoomMemberDTO adminAssign(Long messageRoomId, Long memberId, Boolean isAdmin){
        final MessageRoomMember member = messageRoomMemberRepository.findByMessageRoomIdAndUserId(messageRoomId, memberId);
        member.setIsAdmin(isAdmin);
        return messageRoomMemberMapper.toMessageRoomMemberDTO(messageRoomMemberRepository.save(member),new MessageRoomMemberDTO());
    }

}
