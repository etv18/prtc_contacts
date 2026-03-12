package com.example.contacts.mappers.imp;

import java.util.UUID;

import org.springframework.stereotype.Component;

import com.example.contacts.dto.ContactDto;
import com.example.contacts.entities.Contact;
import com.example.contacts.entities.Tag;
import com.example.contacts.mappers.ContactMapper;

@Component
public class ContactMapperImpl implements ContactMapper{

    @Override
    public Contact toEntity(ContactDto contactDto) {
        Tag tag = null;
        
        if(contactDto.tagId() != null){
            tag = new Tag();
            tag.setId(contactDto.tagId());
        }

        return new Contact(
            contactDto.id(),
            contactDto.name(),
            contactDto.telephone(),
            contactDto.email(),
            tag,
            null,
            null
        );
    }

    @Override
    public ContactDto toDto(Contact contact) {
        UUID tagId = null;

        if(contact.getTag().getId() != null)
            tagId = contact.getTag().getId();
        
        return new ContactDto(
            contact.getId(),
            contact.getName(),
            contact.getTelephone(),
            contact.getEmail(),
            tagId,
            contact.getCreatedAt()
        );
    }

}
