package com.bootcamp.book;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.NoSuchElementException;

@Transactional
@Service
public class BookService {

    private final BookRepository bookRepository;

    @Autowired
    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @Transactional(readOnly = true)
    public Page<Book> getAllBooks(Pageable pageable){
        return bookRepository.findAll(pageable);
    }

    @Transactional(readOnly = true)
    public Book getBook(Long bookId){
        return bookRepository.findById(bookId)
                .orElseThrow(()-> new NoSuchElementException("The book with id: " + bookId + " was not found."));
    }

    public Long createBook(Book b){
        boolean bookExists = bookRepository.existsByTitleAndAuthor(b.getTitle(), b.getAuthor());
        if (bookExists){
            throw new IllegalArgumentException("The book: " + b.getTitle() + " by " + b.getAuthor() + " already exists.");
        }
        return bookRepository.save(b).getId();
    }

    public void deleteBook(Long bookId){
        boolean bookExists = bookRepository.existsById(bookId);
        if (!bookExists){
            throw new NoSuchElementException("The book with id: " + bookId + " does not exist.");
        }
        bookRepository.deleteById(bookId);
    }

    public Book updateBook(Long bookId, Book xUpdate){
        Book existingBook = bookRepository.findById(bookId)
                .orElseThrow(() -> new NoSuchElementException("The book with id: " + bookId + " does not exist."));
        boolean bookExists = bookRepository.existsByTitleAndAuthorAndIdIsNot(xUpdate.getTitle(), xUpdate.getAuthor(), bookId);
        if (bookExists){
            throw new IllegalArgumentException("The book : " + xUpdate.getTitle() + " by " + xUpdate.getAuthor() +  " already exists.");
        }
        existingBook.setTitle(xUpdate.getTitle());
        existingBook.setAuthor(xUpdate.getAuthor());
        return existingBook;
    }
}
