package com.Backkend.controller;

import com.Backkend.model.Chat;
import com.Backkend.service.ChatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/chats")
@CrossOrigin(origins = "http://localhost:3000")
public class ChatController {

    @Autowired
    private ChatService chatService;

    @GetMapping
    public List<Chat> getAllChats() {
        return chatService.getAllChats();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Chat> getChatById(@PathVariable Long id) {
        Optional<Chat> chat = chatService.getChatById(id);
        return chat.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/user/{userId}")
    public List<Chat> getChatsByUser(@PathVariable Long userId) {
        return chatService.getChatsByUserId(userId);
    }

    @PostMapping("/direct")
    public ResponseEntity<Chat> createDirectChat(
            @RequestParam Long user1Id,
            @RequestParam Long user2Id) {
        try {
            Chat chat = chatService.createDirectChat(user1Id, user2Id);
            return ResponseEntity.ok(chat);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PostMapping("/group")
    public ResponseEntity<Chat> createGroupChat(
            @RequestParam String name,
            @RequestBody List<Long> participantIds) {
        try {
            Chat chat = chatService.createGroupChat(name, participantIds);
            return ResponseEntity.ok(chat);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Chat> updateChat(@PathVariable Long id, @RequestBody Chat chatDetails) {
        try {
            Chat updatedChat = chatService.updateChat(id, chatDetails);
            return ResponseEntity.ok(updatedChat);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PutMapping("/{chatId}/participants/{userId}")
    public ResponseEntity<Chat> addParticipant(
            @PathVariable Long chatId,
            @PathVariable Long userId) {
        try {
            Chat chat = chatService.addParticipantToChat(chatId, userId);
            return ResponseEntity.ok(chat);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{chatId}/participants/{userId}")
    public ResponseEntity<Chat> removeParticipant(
            @PathVariable Long chatId,
            @PathVariable Long userId) {
        try {
            Chat chat = chatService.removeParticipantFromChat(chatId, userId);
            return ResponseEntity.ok(chat);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteChat(@PathVariable Long id) {
        try {
            chatService.deleteChat(id);
            return ResponseEntity.ok().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/{chatId}/isParticipant/{userId}")
    public ResponseEntity<Boolean> isUserInChat(
            @PathVariable Long chatId,
            @PathVariable Long userId) {
        boolean isParticipant = chatService.isUserInChat(chatId, userId);
        return ResponseEntity.ok(isParticipant);
    }

    @GetMapping("/unread/{userId}")
    public List<Chat> getChatsWithUnreadMessages(@PathVariable Long userId) {
        return chatService.getChatsWithUnreadMessages(userId);
    }
}