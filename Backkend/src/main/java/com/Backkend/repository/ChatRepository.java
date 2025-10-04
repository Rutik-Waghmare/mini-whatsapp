package com.Backkend.repository;

import com.Backkend.model.Chat;
import com.Backkend.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
import java.util.Optional;

public interface ChatRepository extends JpaRepository<Chat, Long> {

    // Find chats by participant
    @Query("SELECT c FROM Chat c JOIN c.participants p WHERE p.id = :userId")
    List<Chat> findByParticipantId(@Param("userId") Long userId);

    // Find direct chat between two users
    @Query("SELECT c FROM Chat c WHERE c.name IS NULL AND " +
            "EXISTS (SELECT p1 FROM c.participants p1 WHERE p1.id = :user1Id) AND " +
            "EXISTS (SELECT p2 FROM c.participants p2 WHERE p2.id = :user2Id) AND " +
            "SIZE(c.participants) = 2")
    Optional<Chat> findDirectChatBetweenUsers(@Param("user1Id") Long user1Id,
                                              @Param("user2Id") Long user2Id);

    // Find group chats for a user
    @Query("SELECT c FROM Chat c WHERE c.name IS NOT NULL AND " +
            "EXISTS (SELECT p FROM c.participants p WHERE p.id = :userId)")
    List<Chat> findGroupChatsByUserId(@Param("userId") Long userId);

    // Check if user is participant of chat
    @Query("SELECT CASE WHEN COUNT(p) > 0 THEN true ELSE false END " +
            "FROM Chat c JOIN c.participants p WHERE c.id = :chatId AND p.id = :userId")
    boolean isUserParticipant(@Param("chatId") Long chatId, @Param("userId") Long userId);

    // Find chats with unread messages for a user
    @Query("SELECT DISTINCT c FROM Chat c JOIN c.messages m " +
            "WHERE m.isRead = false AND m.sender.id != :userId AND " +
            "EXISTS (SELECT p FROM c.participants p WHERE p.id = :userId)")
    List<Chat> findChatsWithUnreadMessages(@Param("userId") Long userId);
}