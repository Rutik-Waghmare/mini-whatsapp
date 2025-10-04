package com.Backkend.dto;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class ChatDTO {
    private Long id;
    private String name;
    private String displayName;
    private List<UserDTO> participants = new ArrayList<>();
    private MessageDTO lastMessage;
    private int unreadCount;
    private boolean isGroupChat;
    private LocalDateTime createdAt;

    // Constructors
    public ChatDTO() {}

    public ChatDTO(Long id, String name, List<UserDTO> participants) {
        this.id = id;
        this.name = name;
        this.participants = participants;
        this.isGroupChat = name != null && !name.trim().isEmpty();
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) {
        this.name = name;
        this.isGroupChat = name != null && !name.trim().isEmpty();
    }

    public String getDisplayName() { return displayName; }
    public void setDisplayName(String displayName) { this.displayName = displayName; }

    public List<UserDTO> getParticipants() { return participants; }
    public void setParticipants(List<UserDTO> participants) { this.participants = participants; }

    public MessageDTO getLastMessage() { return lastMessage; }
    public void setLastMessage(MessageDTO lastMessage) { this.lastMessage = lastMessage; }

    public int getUnreadCount() { return unreadCount; }
    public void setUnreadCount(int unreadCount) { this.unreadCount = unreadCount; }

    public boolean isGroupChat() { return isGroupChat; }
    public void setGroupChat(boolean groupChat) { isGroupChat = groupChat; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}