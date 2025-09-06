package com.example.npSpringNew.service;

import com.example.npSpringNew.entity.Book;
import com.example.npSpringNew.entity.Offer;

import java.util.List;

public interface BookService {

    List<Book> getAllBook();

    List<Book> getBookById(int id);

    List<Book> getBookCategory(String category);
}
