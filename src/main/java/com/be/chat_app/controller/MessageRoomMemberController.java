package com.be.chat_app.controller;

import com.be.chat_app.dto.MessageRoomMemberDTO;
import com.be.chat_app.service.MessageRoomMemberService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping(value = "${api.prefix}/messageroommember")
public class MessageRoomMemberController {
    private final MessageRoomMemberService messageRoomMemberService;

    @PostMapping("/update-last-seen/{roomId}/{memberId}")
    public ResponseEntity<MessageRoomMemberDTO> updateLastSeen(@PathVariable Long roomId, @PathVariable Long memberId){
return ResponseEntity.ok(messageRoomMemberService.updateLastSeen(roomId, memberId));

    }

    @PostMapping("/add-members/{roomId}")
    public ResponseEntity<List<MessageRoomMemberDTO>> addMembers (@PathVariable final Long roomId, @RequestBody final List<MessageRoomMemberDTO> memberDTOs ){
        return ResponseEntity.ok(messageRoomMemberService.addMembers(roomId, memberDTOs));
    }

    @DeleteMapping("remove-member/{roomId}/{memberId}")
    public ResponseEntity<Boolean> removeMember(@PathVariable Long roomId, @PathVariable Long memberId){
        return ResponseEntity.ok(messageRoomMemberService.removeMember(roomId, memberId));
    }

    @PostMapping("/make-admin/{roomId}/{memberId}")
    public ResponseEntity<MessageRoomMemberDTO> makeAdmin(@PathVariable Long roomId, @PathVariable Long memberId){
    return ResponseEntity.ok(messageRoomMemberService.adminAssign(roomId, memberId, true));
    }

    @PostMapping("/remove-admin/{roomId}/{memberId}")
    public ResponseEntity<MessageRoomMemberDTO> removeAdmin(@PathVariable Long roomId, @PathVariable Long memberId){
        return ResponseEntity.ok(messageRoomMemberService.adminAssign(roomId, memberId, false));
    }
}
