package com.example.npSpringNew.service.impl;


import com.example.npSpringNew.entity.Contact;
import com.example.npSpringNew.repositories.ContactRepo;
import com.example.npSpringNew.repositories.GetOfferRepo;
import com.example.npSpringNew.service.ContactService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ContactServiceImpl implements ContactService {

    @Autowired
    private ContactRepo contactRepo;


    @Override
    public Contact saveComment(Contact contact) {
        return contactRepo.save(contact);
    }
}
