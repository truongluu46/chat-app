package com.be.chat_app.repository;

import com.be.chat_app.entity.MessageRoomMember;
import com.be.chat_app.entity.MessageRoomMemberKey;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface MessageRoomMemberRepository extends JpaRepository<MessageRoomMember, MessageRoomMemberKey> {

    Optional<MessageRoomMember> findById(Long messageRoomId);


}
