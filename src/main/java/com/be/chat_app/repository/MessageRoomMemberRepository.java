package com.be.chat_app.repository;

import com.be.chat_app.entity.MessageRoomMember;
import com.be.chat_app.entity.MessageRoomMemberKey;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MessageRoomMemberRepository extends JpaRepository<MessageRoomMember, MessageRoomMemberKey> {
    List<MessageRoomMember> findByMessageRoomId(Long messageRoomId);

    MessageRoomMember findByMessageRoomIdAndUserId(Long messageRoomId, Long userId);

}
