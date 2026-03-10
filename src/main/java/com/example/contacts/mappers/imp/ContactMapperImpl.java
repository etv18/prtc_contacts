package com.example.contacts.mappers.imp;

import org.springframework.stereotype.Component;

import com.example.contacts.dto.ContactDto;
import com.example.contacts.entities.Contact;
import com.example.contacts.mappers.ContactMapper;

@Component
public class ContactMapperImpl implements ContactMapper{

    @Override
    public Contact toEntity(ContactDto contactDto) {
        return new Contact(
            contactDto.id(),
            contactDto.name(),
            contactDto.telephone(),
            contactDto.email(),
            contactDto.tag(),
            null,
            null
        );
    }

    @Override
    public ContactDto toDto(Contact contact) {
        return new ContactDto(
            contact.getId(),
            contact.getName(),
            contact.getTelephone(),
            contact.getEmail(),
            contact.getTag(),
            contact.getCreatedAt()
        );
    }

}
