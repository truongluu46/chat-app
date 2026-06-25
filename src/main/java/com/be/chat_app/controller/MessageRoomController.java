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
        return ResponseEntity.ok(messageRoomService.findMessageRoomByMembers(members));
    }

    @PostMapping("/create-chat-room")
    public ResponseEntity<MessageRoomDTO> createChatRoom(@RequestParam final List<String> members, @RequestParam final String username){
        return ResponseEntity.ok(messageRoomService.createMessageRoom(members, username));
    }

    @GetMapping("/find-chat-room-at-least-one-content/{username}")
    public ResponseEntity<List<MessageRoomDTO>> findMessageRoomAtLeastOneContent(@PathVariable final String username){
        return ResponseEntity.ok(messageRoomService.findMessageRoomAtLeastOneContent(username));
    }

    @GetMapping("/{roomId}")
    public ResponseEntity<MessageRoomDTO> findByRoomId(@PathVariable Long roomId){
        return ResponseEntity.ok(messageRoomService.findByRoomId(roomId));
    }

    @PostMapping("/update-messageroom-name/{roomId}")
    public ResponseEntity<MessageRoomDTO> updateChatRoomName(@PathVariable Long roomId, @RequestBody String name) {
        return ResponseEntity.ok(messageRoomService.updateChatRoomName(roomId,name));
    }
}
