package com.klu.skillab6.controller;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.klu.skillab6.model.Book;

@RestController
public class LibraryController {

    List<Book> bookList = new ArrayList<>();

    // 1 welcome message
    @GetMapping("/welcome")
    public String welcome() {

        return "Welcome to Online Library System";
    }

    // 2 total book count
    @GetMapping("/count")
    public int countBooks() {

        return 500;
    }

    // 3 book price
    @GetMapping("/price")
    public double bookPrice() {

        return 399.99;
    }

    // 4 list of books
    @GetMapping("/books")
    public List<String> getBooks() {

        return Arrays.asList(
                "Java Programming",
                "Spring Boot",
                "Python",
                "Data Structures"
        );
    }

    // 5 book by id
    @GetMapping("/books/{id}")
    public String bookById(@PathVariable int id) {

        return "Details of Book ID: " + id;
    }

    // 6 search book
    @GetMapping("/search")
    public String searchBook(@RequestParam String title) {

        return "Searching book: " + title;
    }

    // 7 author name
    @GetMapping("/author/{name}")
    public String authorName(@PathVariable String name) {

        return "Books written by: " + name;
    }

    // 8 add book
    @PostMapping("/addbook")
    public String addBook(@RequestBody Book book) {

        bookList.add(book);

        return "Book Added Successfully";
    }

    // 9 view books
    @GetMapping("/viewbooks")
    public List<Book> viewBooks() {

        return bookList;
    }
}