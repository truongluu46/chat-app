package com.be.chat_app.controller;

import com.be.chat_app.dto.MessageContentDTO;
import com.be.chat_app.dto.MessageRoomMemberDTO;
import com.be.chat_app.dto.UserDTO;
import com.be.chat_app.service.MessageContentService;
import com.be.chat_app.service.MessageRoomMemberService;
import com.be.chat_app.service.impl.MessageRoomService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping(value = "${api.prefix}/messagecontents")
public class MessageContentController {
    private final MessageContentService messageContentService;
    private final MessageRoomMemberService messageRoomMemberService;
    private final SimpMessagingTemplate template;
    private final SimpMessagingTemplate simpMessagingTemplate;

    @GetMapping("/{roomId}")
    public ResponseEntity<List<MessageContentDTO>> getMessageByRoomId(@PathVariable Long roomId){
        return ResponseEntity.ok(messageContentService.getMessageByRoomId(roomId));
    }

    @MessageMapping("/send-message")
    public void sendmessage (@RequestBody MessageContentDTO messageContentDTO) {
        final MessageContentDTO saved = messageContentService.save(messageContentDTO);
        final List<MessageRoomMemberDTO> members = messageRoomMemberService.findByMessageRoomId(messageContentDTO.getMessageRoomId());
        members.forEach(member -> {
            simpMessagingTemplate.convertAndSendToUser(member.getUsername(), "/queue/messages", saved);
        });

    }


}
