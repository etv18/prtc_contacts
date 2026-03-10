package com.example.contacts.services.imp;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.example.contacts.entities.Contact;
import com.example.contacts.repositories.ContactRepository;
import com.example.contacts.services.ContactService;

@Service
public class ContactServiceImpl implements ContactService{
    private final ContactRepository repository;
    
    public ContactServiceImpl(ContactRepository repository) {
        this.repository = repository;
    }

    @Override
    public Optional<Contact> getContact(UUID contactId) {
        return repository.findById(contactId);
    }

    @Override
    public Contact createContact(Contact contact) {
        if (contact.getId() != null)
            throw new IllegalArgumentException("This new record already has an id.");

        if(contact.getName() == null || contact.getName().isBlank())
            throw new IllegalArgumentException("You must add a valid name");

        if(contact.getTelephone() == null || contact.getTelephone().isBlank())
            throw new IllegalArgumentException("You must add a valid telephone number.");

        LocalDateTime now = LocalDateTime.now();

        Contact newContact = new Contact(
            null,
            contact.getName(),
            contact.getTelephone(),
            contact.getEmail(),
            contact.getTag(),
            now,
            now
        );

        return repository.save(newContact);
    }

}
