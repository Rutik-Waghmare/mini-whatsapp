package com.Backkend.dto;

import java.time.LocalDateTime;

public class MessageDTO {
    private Long id;
    private String content;
    private Long senderId;
    private String senderName;
    private Long chatId;
    private LocalDateTime timestamp;
    private boolean read;
    private boolean isOwnMessage;

    // Constructors
    public MessageDTO() {}

    public MessageDTO(Long id, String content, Long senderId, String senderName,
                      Long chatId, LocalDateTime timestamp, boolean read) {
        this.id = id;
        this.content = content;
        this.senderId = senderId;
        this.senderName = senderName;
        this.chatId = chatId;
        this.timestamp = timestamp;
        this.read = read;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    public Long getSenderId() { return senderId; }
    public void setSenderId(Long senderId) { this.senderId = senderId; }

    public String getSenderName() { return senderName; }
    public void setSenderName(String senderName) { this.senderName = senderName; }

    public Long getChatId() { return chatId; }
    public void setChatId(Long chatId) { this.chatId = chatId; }

    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }

    public boolean isRead() { return read; }
    public void setRead(boolean read) { this.read = read; }

    public boolean isOwnMessage() { return isOwnMessage; }
    public void setOwnMessage(boolean ownMessage) { isOwnMessage = ownMessage; }
}