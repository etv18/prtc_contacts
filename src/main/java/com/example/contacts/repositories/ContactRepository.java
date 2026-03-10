package com.example.contacts.repositories;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.contacts.entities.Contact;

@Repository
public interface ContactRepository extends JpaRepository<Contact, UUID>{
    
}
