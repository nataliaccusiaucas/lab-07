package com.example.flyaway.user.dto;

public class UserIdDTO {
    private String id;

    public UserIdDTO() {}
    public UserIdDTO(Long id) { this.id = id != null ? id.toString() : null; }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
}
