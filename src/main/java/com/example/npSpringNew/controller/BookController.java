package com.example.npSpringNew.controller;

import com.example.npSpringNew.ResponseDAO.OfferGetByBookDao;
import com.example.npSpringNew.ResponseDAO.OfferGetByLocationDao;
import com.example.npSpringNew.entity.Book;
import com.example.npSpringNew.entity.Offer;
import com.example.npSpringNew.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:3030") // Allow CORS for this controller
public class BookController {

    @Autowired
    private BookService bookService;

    @RequestMapping(method = RequestMethod.GET,value = "/get/all/book",produces = "application/json")
    public List<Book> getByAllBook(){
        return bookService.getAllBook();
    }

    @RequestMapping(method = RequestMethod.GET,value = "/get/books/by/id",produces = "application/json")
    public ResponseEntity<OfferGetByBookDao> getByAllBookById(@RequestParam(value = "id",required = true)int id){
        List<Book> books=bookService.getBookById(id);
        OfferGetByBookDao offerGetByBookDao=new OfferGetByBookDao(books);
        return ResponseEntity.ok(offerGetByBookDao);
    }

    @RequestMapping(method = RequestMethod.GET,value = "/get/by/category",produces = "application/json")
    public ResponseEntity<OfferGetByBookDao> getByCategory(@RequestParam(value = "category",required = true)String category){
        List<Book> books=bookService.getBookCategory(category);
        OfferGetByBookDao offerGetByBookDao=new OfferGetByBookDao(books);
        return ResponseEntity.ok(offerGetByBookDao);
    }
}
