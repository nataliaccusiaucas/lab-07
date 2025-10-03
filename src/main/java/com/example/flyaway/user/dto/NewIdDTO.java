package com.example.flyaway.user.dto;

public class NewIdDTO {
    private Long id;

    public NewIdDTO(Long id) {
        this.id = id;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
}
