package com.Backkend.service;

import com.Backkend.model.Message;
import com.Backkend.repository.MessageRepository;
import com.Backkend.repository.ChatRepository;
import com.Backkend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class MessageService {

    @Autowired
    private MessageRepository messageRepository;

    @Autowired
    private ChatRepository chatRepository;

    @Autowired
    private UserRepository userRepository;

    public List<Message> getMessagesByChatId(Long chatId) {
        return messageRepository.findByChatIdOrderByTimestampAsc(chatId);
    }

    public Message sendMessage(Message message) {
        // Verify that the sender is a participant of the chat
        boolean isParticipant = chatRepository.isUserParticipant(
                message.getChat().getId(),
                message.getSender().getId()
        );

        if (!isParticipant) {
            throw new RuntimeException("User is not a participant of this chat");
        }

        return messageRepository.save(message);
    }

    public Message markAsRead(Long messageId) {
        Message message = messageRepository.findById(messageId)
                .orElseThrow(() -> new RuntimeException("Message not found"));

        message.setRead(true);
        return messageRepository.save(message);
    }

    public void deleteMessage(Long id) {
        Message message = messageRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Message not found"));
        messageRepository.delete(message);
    }

    public List<Message> getMessagesBySender(Long senderId) {
        return messageRepository.findBySenderId(senderId);
    }

    public void markAllMessagesAsRead(Long chatId, Long userId) {
        List<Message> messages = messageRepository.findByChatIdOrderByTimestampAsc(chatId);
        for (Message message : messages) {
            if (!message.isRead() && !message.getSender().getId().equals(userId)) {
                message.setRead(true);
                messageRepository.save(message);
            }
        }
    }
}