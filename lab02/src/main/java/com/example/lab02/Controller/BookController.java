package com.example.lab02.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.lab02.Model.Book;
import com.example.lab02.Service.BookService;

@Controller
public class BookController {

    @Autowired
    private BookService bookService;

    // Trang chủ - danh sách sách
    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("books", bookService.getAllBooks());
        return "books";
    }

    // Trang danh sách sách
    @GetMapping("/books")
    public String listBooks(Model model) {
        model.addAttribute("books", bookService.getAllBooks());
        return "books";
    }

    // Trang thêm sách mới
    @GetMapping("/add-book")
    public String showAddBookForm(Model model) {
        model.addAttribute("book", new Book());
        return "add-book";
    }

    // Xử lý thêm sách
    @PostMapping("/add-book")
    public String addBook(@ModelAttribute Book book) {
        // Tự động tạo ID mới
        int newId = bookService.getAllBooks().size() + 1;
        book.setId(newId);
        bookService.addBook(book);
        return "redirect:/books";
    }

    // Trang sửa sách
    @GetMapping("/edit-book/{id}")
    public String showEditBookForm(@PathVariable int id, Model model) {
        Book book = bookService.getBookById(id);
        if (book != null) {
            model.addAttribute("book", book);
            return "edit-book";
        }
        return "redirect:/books";
    }

    // Xử lý sửa sách
    @PostMapping("/edit-book/{id}")
    public String updateBook(@PathVariable int id, @ModelAttribute Book book) {
        bookService.updateBook(id, book);
        return "redirect:/books";
    }

    // Xóa sách
    @GetMapping("/delete-book/{id}")
    public String deleteBook(@PathVariable int id) {
        bookService.deleteBook(id);
        return "redirect:/books";
    }

    // REST API endpoints
    @GetMapping("/api/books")
    @ResponseBody
    public List<Book> getAllBooksApi() {
        return bookService.getAllBooks();
    }

    @GetMapping("/api/books/{id}")
    @ResponseBody
    public Book getBookByIdApi(@PathVariable int id) {
        return bookService.getBookById(id);
    }

    @PostMapping("/api/books")
    @ResponseBody
    public String addBookApi(@RequestBody Book book) {
        bookService.addBook(book);
        return "Book added successfully!";
    }

    @PutMapping("/api/books/{id}")
    @ResponseBody
    public String updateBookApi(@PathVariable int id, @RequestBody Book updatedBook) {
        bookService.updateBook(id, updatedBook);
        return "Book updated successfully!";
    }

    @DeleteMapping("/api/books/{id}")
    @ResponseBody
    public String deleteBookApi(@PathVariable int id) {
        bookService.deleteBook(id);
        return "Book deleted successfully!";
    }
}
