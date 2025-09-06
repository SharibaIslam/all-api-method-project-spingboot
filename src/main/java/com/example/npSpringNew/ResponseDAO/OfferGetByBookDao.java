package com.example.npSpringNew.ResponseDAO;

import com.example.npSpringNew.entity.Book;
import com.example.npSpringNew.entity.Offer;

import java.util.List;

public class OfferGetByBookDao {

    public OfferGetByBookDao(List<Book> books) {
        this.books = books;
    }


    public List<Book> getBooks() {
        return books;
    }

    public void setBooks(List<Book> books) {
        this.books = books;
    }

    private List<Book> books;
}
