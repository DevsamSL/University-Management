package com.bootcamp.book;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/v1/books")
@PreAuthorize("hasAnyRole('LIBRA', 'ADMIN')")
public class BookController {

    private final BookService bookService;

    @Autowired
    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('LIBRA', 'COOR', 'ADMIN')")
    public Page<Book> getBooks(@PageableDefault(size = 4, page = 0) Pageable pageable){
        return bookService.getAllBooks(pageable);
    }

    @GetMapping("{bookId}")
    @PreAuthorize("hasAnyRole('LIBRA', 'COOR', 'ADMIN')")
    public Book getBook(@PathVariable("id") Long bookId){
        return bookService.getBook(bookId);
    }

    @PostMapping
    public ResponseEntity<Long> createBook(@RequestBody Book b){
        Long bookId = bookService.createBook(b);
        return new ResponseEntity<>(bookId, HttpStatus.CREATED);
    }

    @DeleteMapping("{bookId}")
    public ResponseEntity<?> deleteBook(@PathVariable("id") Long bookId){
        bookService.deleteBook(bookId);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @PutMapping("{bookId}")
    public Book updateBook(@PathVariable("id") Long bookId, @RequestBody Book xUpdate){
        return bookService.updateBook(bookId, xUpdate);
    }
}
