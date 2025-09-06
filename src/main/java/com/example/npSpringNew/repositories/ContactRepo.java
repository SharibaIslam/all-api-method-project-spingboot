package com.example.npSpringNew.repositories;

import com.example.npSpringNew.entity.Contact;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
@Qualifier(value = "ContactRepo")
public interface ContactRepo extends JpaRepository<Contact,Long> {

}
