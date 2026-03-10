package com.example.contacts.mappers;

import com.example.contacts.dto.ContactDto;
import com.example.contacts.entities.Contact;

public interface ContactMapper {
    Contact toEntity(ContactDto contactDto);
    ContactDto toDto(Contact contact);
}
