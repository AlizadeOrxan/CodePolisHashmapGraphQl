package com.ltc.library.service;

import com.ltc.library.model.Book;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class BookService {


    private final Map<String , Book> books = new HashMap<>();
    private int counter = 1 ;

    public BookService() {
        books.put("1", new Book("1", "The Great Gatsby", "F. Scott Fitzgerald"));
        books.put("2", new Book("2", "To Kill a Mockingbird", "Harper Lee"));
        books.put("3", new Book("3", "1984", "George Orwell"));
    }


    public List<Book> findAll() {
        return new ArrayList<>(books.values());
    }



    public Book getBookById(String id) {
        return books.get(id);
    }


    public Book createBook(String title , String author ){
        String bookId = String.valueOf(counter++);

        Book book = new Book(bookId, title, author);

        books.put(bookId, book);

        return book;
    }


    public Book updateBook(String id , String title , String author ){
        Book book = books.get(id);

        if (book != null) {
            book.setTitle(title);
            book.setAuthor(author);
        }

        return book;
    }

    public Boolean deleteBookId(String id ){
        return books.remove(id) != null;
    }



}
