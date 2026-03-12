package com.example.contacts.dto;

import java.time.LocalDateTime;
import java.util.UUID;

//import com.example.contacts.entities.Tag;

public record ContactDto(
    UUID id,
    String name,
    String telephone,
    String email,
    UUID tagId,
    LocalDateTime createdAt
) {
    
}
