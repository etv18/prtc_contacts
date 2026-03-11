package com.example.contacts.services;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import com.example.contacts.entities.Contact;

public interface ContactService {
    List<Contact> listContacts();
    Optional<Contact> getContact(UUID contactId);
    Contact createContact(Contact contact);
    Contact updateContact(UUID contactId, Contact contact);
    void deleteContact(UUID contactId);
}
