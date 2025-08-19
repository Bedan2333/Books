package com.bedo.books;

import com.bedo.books.Book;

import java.util.List;

public interface BookService {
    Book addBook(Book book);
    Book getBook(Long id);
    void deleteBook(Long id);
    List<Book> getAllBooks();
    Long getBookCount();
}