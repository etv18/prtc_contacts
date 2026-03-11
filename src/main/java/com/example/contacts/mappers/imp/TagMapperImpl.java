package com.example.contacts.mappers.imp;

import java.util.Optional;

import org.springframework.stereotype.Component;

import com.example.contacts.dto.TagDto;
import com.example.contacts.entities.Tag;
import com.example.contacts.mappers.ContactMapper;
import com.example.contacts.mappers.TagMapper;

@Component
public class TagMapperImpl implements TagMapper{

    private final ContactMapper contactMapper;

    public TagMapperImpl(ContactMapper contactMapper) {
        this.contactMapper = contactMapper;
    }

    @Override
    public Tag toEntity(TagDto tagDto) {
        
        return new Tag(
            tagDto.id(),
            tagDto.name(),
            Optional.ofNullable(tagDto.contacts()).map(
                contacts -> contacts.stream().map(contactMapper::toEntity).toList()
            ).orElse(null),
            tagDto.createdAt(),
            tagDto.updatedAt()
        );
    }

    @Override
    public TagDto tDto(Tag tag) {
        
        return new TagDto(
            tag.getId(),
            tag.getName(),
            Optional.ofNullable(tag.getContacts()).map(
                contacts -> contacts.stream().map(contactMapper::toDto).toList()
            ).orElse(null),
            tag.getCreatedAt(),
            tag.getUpdatedAt()
        );
    }
}