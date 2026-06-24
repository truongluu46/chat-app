package com.be.chat_app.repository;

import com.be.chat_app.entity.MessageContent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface MessageContentRepository extends JpaRepository<MessageContent, Long> {

    Optional<MessageContent> findTopByMessageRoomIdOrderByDateSentDesc(Long messageRoomId);

    List<MessageContent> findByMessageRoomIdOrderByDateSent(Long messageRoomId);


    @Query("""
                SELECT COUNT(*)
                FROM MessageContent messageContent
                JOIN MessageRoomMember messageRoomMember
                                ON messageContent.messageRoom = messageRoomMember.messageRoom
                WHERE messageRoomMember.user.id = :userId
                                AND messageContent.messageRoom.id = :messageRoomId
                                AND messageContent.user.id <> :userId
                                AND messageContent.dateSent > messageRoomMember.lastSeen
                                                """)
    Long countUnseenMessage(Long messageRoomId, Long userId);
}
