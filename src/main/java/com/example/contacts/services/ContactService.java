package com.example.contacts.services;

import java.util.Optional;
import java.util.UUID;

import com.example.contacts.entities.Contact;

public interface ContactService {
    Optional<Contact> getContact(UUID contactId);
    Contact createContact(Contact contact);
}
