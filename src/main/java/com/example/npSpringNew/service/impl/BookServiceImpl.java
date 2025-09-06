package com.example.npSpringNew.service.impl;

import com.example.npSpringNew.entity.Book;
import com.example.npSpringNew.repositories.GetBookRepo;
import com.example.npSpringNew.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookServiceImpl implements BookService {

    @Autowired
    private GetBookRepo getBookRepo;
    @Override
    public List<Book> getAllBook() {
        return getBookRepo.findBy_allBook();
    }

    @Override
    public List<Book> getBookById(int id) {
        return getBookRepo.findBy_id(id);
    }

    @Override
    public List<Book> getBookCategory(String category) {
        return getBookRepo.findBy_category(category);
    }
}
