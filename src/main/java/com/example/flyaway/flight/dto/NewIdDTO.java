package com.example.flyaway.flight.dto;

public class NewIdDTO {
    public Long id;

    public NewIdDTO(Long id) {
        this.id = id;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
}
