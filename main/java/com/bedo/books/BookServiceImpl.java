package com.bedo.books;

import com.bedo.books.Book;
import com.bedo.books.BookService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class BookServiceImpl implements BookService {

    private final Map<Long, Book> bookStore = new HashMap<>();
    private Long nextId = 1L;

    @Override
    public synchronized Book addBook(Book book) {
        if (book.getId() == null) {
            book.setId(nextId++);
        }
        bookStore.put(book.getId(), book);
        return book;
    }

    @Override
    public synchronized Book getBook(Long id) {
        return bookStore.get(id);
    }

    @Override
    public synchronized void deleteBook(Long id) {
        bookStore.remove(id);
    }

    @Override
    public synchronized List<Book> getAllBooks() {
        return new ArrayList<>(bookStore.values());
    }

    @Override
    public synchronized Long getBookCount() {
        return (long) bookStore.size();
    }
}