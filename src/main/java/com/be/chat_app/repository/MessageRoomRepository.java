package com.be.chat_app.repository;

import com.be.chat_app.entity.MessageRoom;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface MessageRoomRepository extends JpaRepository<MessageRoom, Long> {

// part 9 -30p
    @Query("""
            SELECT messageRoom
            FROM MessageRoom messageRoom
            JOIN MessageRoomMember messageRoomMember
            ON messageRoomMember.messageRoom = messageRoom
            GROUP BY messageRoom.id 
            HAVING COUNT(CASE WHEN messageRoomMember.user.username IN :members THEN 1 END) = :size
                        AND COUNT(*) = :size
            """)
    Optional<MessageRoom> findMessageRoomByMembers(@Param("members") final List<String> members,@Param("size") final int size);



    @Query("""
            SELECT messageRoom
            FROM MessageRoom messageRoom
            JOIN MessageRoomMember messageRoomMember
                        ON messageRoomMember.messageRoom = messageRoom
            JOIN MessageContent messageContent
                        ON messageContent.messageRoom = messageRoom
            WHERE messageRoomMember.user.username = :username
            GROUP BY messageRoom.id 
            HAVING COUNT(messageContent) > 0
            ORDER BY MAX(messageContent.dateSent) DESC 
            """)
    List<MessageRoom> findMessageRoomAtLeastOneContent(final String username);
}
