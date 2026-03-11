package com.example.contacts.controllers;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.contacts.dto.ContactDto;
import com.example.contacts.entities.Contact;
import com.example.contacts.mappers.ContactMapper;
import com.example.contacts.services.ContactService;

@RestController
@RequestMapping(path = "/api/v1/contacts")
public class ContactController {

    private final ContactService service;
    private final ContactMapper mapper;
    
    public ContactController(ContactService service, ContactMapper mapper) {
        this.service = service;
        this.mapper = mapper;
    }

    @GetMapping(path = "/{contact_id}")
    public Optional<ContactDto> getContact(
        @PathVariable("contact_id") UUID contactId
    ){
        return service.getContact(contactId).map(mapper::toDto);
    }
    
    @PostMapping
    public ContactDto createContact(@RequestBody ContactDto contactDto){
        Contact createdContact = service.createContact(mapper.toEntity(contactDto));
        return mapper.toDto(createdContact);
    }

    @PutMapping(path = "/{contact_id}")
    public ContactDto updateContactDto(
        @PathVariable("contact_id") UUID contactId,
        @RequestBody ContactDto contactDto
    ){
        Contact updatedTask = service.updateContact(contactId, mapper.toEntity(contactDto));
        return mapper.toDto(updatedTask);
    }

    @GetMapping(path = "/all")
    public List<ContactDto> listContacts(){
        return service.listContacts().stream().map(mapper::toDto).toList();
    }

    @DeleteMapping(path = "/{contact_id}")
    public void deleteContact(
        @PathVariable("contact_id") UUID contactId
    ){
        service.deleteContact(contactId);
    }
}
