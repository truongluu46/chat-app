package com.be.chat_app.service;

import com.be.chat_app.dto.MessageContentDTO;
import com.be.chat_app.entity.MessageContent;
import com.be.chat_app.mapper.MessageContentMapper;
import com.be.chat_app.repository.MessageContentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MessageContentService {
    private final MessageContentRepository messageContentRepository;
    private final MessageContentMapper messageContentMapper;

    public MessageContentDTO getLastMessage(Long messageRoomId){
        return messageContentRepository.findTopByMessageRoomIdOrderByDateSentDesc(messageRoomId)
                .map(m -> messageContentMapper.toMessageContentDTO(m, new MessageContentDTO()))
                .orElse(null);
    }

    public List<MessageContentDTO> getMessageByRoomId(Long messageRoomId){
        return messageContentRepository.findByMessageRoomIdOrderByDateSent(messageRoomId)
                .stream()
                .map(m->messageContentMapper.toMessageContentDTO(m, new MessageContentDTO()))
                .toList();
    }

    public MessageContentDTO save(MessageContentDTO messageContentDTO){
        final MessageContent messageContent =
                messageContentRepository.save(messageContentMapper.toMessageContent(messageContentDTO, new MessageContent()));
        return messageContentMapper.toMessageContentDTO(messageContent, new MessageContentDTO());
    }

    public Long countUnseenMessage(Long messageRoomId, Long userId){
        return messageContentRepository.countUnseenMessage(messageRoomId, userId);
    }
}
