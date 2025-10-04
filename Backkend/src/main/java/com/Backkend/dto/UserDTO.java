package com.Backkend.dto;

import java.time.LocalDateTime;

public class UserDTO {
    private Long id;
    private String username;
    private String profilePicture;
    private String status;
    private LocalDateTime lastSeen;
    private LocalDateTime createdAt;
    private boolean online;

    // Constructors
    public UserDTO() {}

    public UserDTO(Long id, String username, String profilePicture, String status,
                   LocalDateTime lastSeen, LocalDateTime createdAt) {
        this.id = id;
        this.username = username;
        this.profilePicture = profilePicture;
        this.status = status;
        this.lastSeen = lastSeen;
        this.createdAt = createdAt;
        this.online = lastSeen != null && lastSeen.isAfter(LocalDateTime.now().minusMinutes(5));
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getProfilePicture() { return profilePicture; }
    public void setProfilePicture(String profilePicture) { this.profilePicture = profilePicture; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public LocalDateTime getLastSeen() { return lastSeen; }
    public void setLastSeen(LocalDateTime lastSeen) {
        this.lastSeen = lastSeen;
        this.online = lastSeen != null && lastSeen.isAfter(LocalDateTime.now().minusMinutes(5));
    }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public boolean isOnline() { return online; }
    public void setOnline(boolean online) { this.online = online; }
}