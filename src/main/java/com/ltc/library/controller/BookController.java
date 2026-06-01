package com.ltc.library.controller;

import com.ltc.library.model.Book;
import com.ltc.library.service.BookService;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Controller
@RestController
@RequestMapping(path = "/api/books")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping
    @QueryMapping(name = "books")
    public List<Book> getAllBooks() {
        return bookService.findAll();
    }


    @QueryMapping(name = "book")
    public Book getBookById(@Argument String id) {
        return bookService.getBookById(id);
    }

    @MutationMapping
    public Book createBook(@Argument String title , @Argument String author){
        return bookService.createBook(title,author);
    }

    @MutationMapping
    public Book updateBook(@Argument String id , @Argument String title , @Argument String author){
        return bookService.updateBook(id,title,author);
    }

    @MutationMapping
    public Boolean deleteBook(@Argument String id){
        return bookService.deleteBookId(id);
    }


}
