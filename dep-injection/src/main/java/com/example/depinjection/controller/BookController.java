package com.example.depinjection.controller;

import com.example.depinjection.service.BookService; // කලින් හැදූ Service එක Import කරගන්න
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
public class BookController {

    private final BookService bookService;

    // Constructor Injection
    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping("/books")
    public List<String> getAllBooks() {
        return bookService.getBooks();
    }
}