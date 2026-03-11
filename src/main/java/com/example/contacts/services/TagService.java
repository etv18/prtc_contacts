package com.example.contacts.services;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import com.example.contacts.entities.Tag;

public interface TagService {
    List<Tag> listTags();
    Optional<Tag> getTag(UUID tagId);
    Tag createTag(Tag tag);
    Tag updateTag(UUID tagId, Tag tag);
    void deleteTag(UUID tagId);
}
