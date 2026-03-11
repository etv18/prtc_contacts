package com.example.contacts.services.imp;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.example.contacts.entities.Tag;
import com.example.contacts.repositories.TagRepository;
import com.example.contacts.services.TagService;

@Service
public class TagServiceImpl implements TagService{

    private final TagRepository tagRepository;

    public TagServiceImpl(TagRepository tagRepository) {
        this.tagRepository = tagRepository;
    }

    @Override
    public List<Tag> listTags() {
        return tagRepository.findAll();
    }

    @Override
    public Optional<Tag> getTag(UUID tagId) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getTag'");
    }

    @Override
    public Tag createTag(Tag tag) {
        if(tag.getId() != null)
            throw new IllegalArgumentException("This new record already has an id.");

        if(tag.getName() == null || tag.getName().isBlank())
            throw new IllegalArgumentException("You must add a valid name");

        LocalDateTime now = LocalDateTime.now();

        Tag newTag = new Tag(
            null,
            tag.getName(),
            tag.getContacts(),
            now,
            now
        );

        return tagRepository.save(newTag);
    }

    @Override
    public Tag updateTag(UUID tagId, Tag tag) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'updateTag'");
    }

    @Override
    public void deleteTag(UUID tagId) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'deleteTag'");
    }

}
