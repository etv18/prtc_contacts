package com.example.contacts.mappers;

import com.example.contacts.dto.TagDto;
import com.example.contacts.entities.Tag;

public interface TagMapper {
    Tag toEntity(TagDto tagDto);
    TagDto tDto(Tag tag);
}
