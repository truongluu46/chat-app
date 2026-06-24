package com.be.chat_app.repository;

import com.be.chat_app.entity.MessageRoomMember;
import com.be.chat_app.entity.MessageRoomMemberKey;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MessageRoomMemberRepository extends JpaRepository<MessageRoomMember, MessageRoomMemberKey> {
    @Query("""
    select mrm
    from MessageRoomMember mrm
    join fetch mrm.user
    where mrm.messageRoom.id = :messageRoomId
""")
    List<MessageRoomMember> findByMessageRoomId(Long messageRoomId);

    MessageRoomMember findByMessageRoomIdAndUserId(Long messageRoomId, Long userId);

}
