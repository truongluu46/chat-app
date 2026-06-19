package com.be.chat_app.service;

import com.be.chat_app.dto.MessageRoomMemberDTO;
import com.be.chat_app.entity.MessageRoomMember;
import com.be.chat_app.entity.User;
import com.be.chat_app.mapper.MessageRoomMemberMapper;
import com.be.chat_app.repository.MessageRoomMemberRepository;
import com.be.chat_app.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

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

}
