package com.be.chat_app.controller;

import com.be.chat_app.dto.MessageRoomMemberDTO;
import com.be.chat_app.service.MessageRoomMemberService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping(value = "${api.prefix}/messageroommember")
public class MessageRoomMemberController {
    private final MessageRoomMemberService messageRoomMemberService;

    @PostMapping("/update-last-seen/{roomId}/{memberId}")
    public ResponseEntity<MessageRoomMemberDTO> updateLastSeen(@PathVariable Long roomId, @PathVariable Long memberId){
return ResponseEntity.ok(messageRoomMemberService.updateLastSeen(roomId, memberId));

    }
}
