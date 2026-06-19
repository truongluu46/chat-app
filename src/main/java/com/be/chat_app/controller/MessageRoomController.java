package com.be.chat_app.controller;

import com.be.chat_app.dto.MessageRoomDTO;
import com.be.chat_app.service.impl.MessageRoomService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RequestMapping(value = "${api.prefix}/message-room")
@RestController
public class MessageRoomController {

    private final MessageRoomService messageRoomService;

    @GetMapping("/find-chat-room")
    public ResponseEntity<MessageRoomDTO> findChatRoomByMember(@RequestParam final List<String> members){
        return ResponseEntity.ok(messageRoomService.findMessageRoomByMember(members));
    }

    @PostMapping("/create-chat-room")
    public ResponseEntity<MessageRoomDTO> createChatRoom(@RequestParam final List<String> members, @RequestParam final String username){
        return ResponseEntity.ok(messageRoomService.createMessageRoom(members, username));
    }

    @GetMapping("/find-chat-room-at-least-one-content/{username}/{roomId}")
    public ResponseEntity<List<MessageRoomDTO>> findMessageRoomAtLeastOneContent(@PathVariable Long messageRoomId,@PathVariable final String username){
        return ResponseEntity.ok(messageRoomService.findMessageRoomAtLeastOneContent(messageRoomId, username));
    }
}
