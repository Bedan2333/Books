package com.bedo.books;

import com.bedo.books.Book;
import com.bedo.books.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/books")
public class BookController {

    private  BookService bookService;

    @Autowired
    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    // LIST MODE
    @GetMapping
    public String getAllBooks(Model model) {
        model.addAttribute("mode", "list");
        model.addAttribute("books", bookService.getAllBooks());
        model.addAttribute("count", bookService.getBookCount());
        return "bookStore";
    }

    // DETAIL MODE
    @GetMapping("/{id}")
    public String getBook(@PathVariable Long id, Model model) {
        Book book = bookService.getBook(id);
        model.addAttribute("mode", "detail");
        model.addAttribute("book", book);
        return "bookStore";
    }

    // ADD FORM MODE
    @GetMapping("/add")
    public String showAddBookForm(Model model) {
        model.addAttribute("mode", "add");
        model.addAttribute("book", new Book());
        return "bookStore";
    }

    // HANDLE ADD FORM SUBMISSION
    @PostMapping("/add")
    public String addBook(@ModelAttribute Book book) {
        bookService.addBook(book);
        return "redirect:/books";
    }

    // DELETE ACTION
    @GetMapping("/delete/{id}")
    public String deleteBook(@PathVariable Long id) {
        bookService.deleteBook(id);
        return "redirect:/books";
    }
}