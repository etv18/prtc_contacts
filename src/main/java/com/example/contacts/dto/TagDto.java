package com.example.contacts.dto;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public record TagDto(
    UUID id,
    String name,
    List<ContactDto> contacts,
    LocalDateTime createdAt,
    LocalDateTime updatedAt
) {

}
