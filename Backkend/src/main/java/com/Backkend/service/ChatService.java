package com.Backkend.service;

import com.Backkend.model.Chat;
import com.Backkend.model.User;
import com.Backkend.repository.ChatRepository;
import com.Backkend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ChatService {

    @Autowired
    private ChatRepository chatRepository;

    @Autowired
    private UserRepository userRepository;

    public List<Chat> getAllChats() {
        return chatRepository.findAll();
    }

    public Optional<Chat> getChatById(Long id) {
        return chatRepository.findById(id);
    }

    public List<Chat> getChatsByUserId(Long userId) {
        return chatRepository.findByParticipantId(userId);
    }

    public Chat createDirectChat(Long user1Id, Long user2Id) {
        // Check if direct chat already exists
        Optional<Chat> existingChat = chatRepository.findDirectChatBetweenUsers(user1Id, user2Id);
        if (existingChat.isPresent()) {
            return existingChat.get();
        }

        User user1 = userRepository.findById(user1Id)
                .orElseThrow(() -> new RuntimeException("User 1 not found"));
        User user2 = userRepository.findById(user2Id)
                .orElseThrow(() -> new RuntimeException("User 2 not found"));

        Chat chat = new Chat();
        chat.getParticipants().add(user1);
        chat.getParticipants().add(user2);
        // Direct chats don't have names

        return chatRepository.save(chat);
    }

    public Chat createGroupChat(String name, List<Long> participantIds) {
        Chat chat = new Chat();
        chat.setName(name);

        for (Long participantId : participantIds) {
            User user = userRepository.findById(participantId)
                    .orElseThrow(() -> new RuntimeException("User not found with id: " + participantId));
            chat.getParticipants().add(user);
        }

        return chatRepository.save(chat);
    }

    public Chat updateChat(Long id, Chat chatDetails) {
        Chat chat = chatRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Chat not found"));

        chat.setName(chatDetails.getName());

        return chatRepository.save(chat);
    }

    public Chat addParticipantToChat(Long chatId, Long userId) {
        Chat chat = chatRepository.findById(chatId)
                .orElseThrow(() -> new RuntimeException("Chat not found"));
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!chat.getParticipants().contains(user)) {
            chat.getParticipants().add(user);
            return chatRepository.save(chat);
        }

        return chat;
    }

    public Chat removeParticipantFromChat(Long chatId, Long userId) {
        Chat chat = chatRepository.findById(chatId)
                .orElseThrow(() -> new RuntimeException("Chat not found"));
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        chat.getParticipants().remove(user);
        return chatRepository.save(chat);
    }

    public void deleteChat(Long id) {
        Chat chat = chatRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Chat not found"));
        chatRepository.delete(chat);
    }

    public boolean isUserInChat(Long chatId, Long userId) {
        return chatRepository.isUserParticipant(chatId, userId);
    }

    public List<Chat> getChatsWithUnreadMessages(Long userId) {
        return chatRepository.findChatsWithUnreadMessages(userId);
    }
}