package com.example.contacts.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.contacts.dto.TagDto;
import com.example.contacts.entities.Tag;
import com.example.contacts.mappers.TagMapper;
import com.example.contacts.services.TagService;

@RestController
@RequestMapping(path = "/api/v1/tags")
public class TagController {
    private final TagService service;
    private final TagMapper mapper;

    public TagController(TagService service, TagMapper mapper) {
        this.service = service;
        this.mapper = mapper;
    }
    
    @GetMapping(path = "/all")
    public List<TagDto> listTag(){
        return service.listTags().stream().map(mapper::tDto).toList();
    }

    @PostMapping
    public TagDto createTagDto(@RequestBody TagDto tagDto) {
        Tag createdTag = service.createTag(mapper.toEntity(tagDto));
        return mapper.tDto(createdTag);
    }
}
