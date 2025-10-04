package com.bookresource.Book.service;

import com.bookresource.Book.model.Book;
import com.bookresource.Book.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookService {
    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    public Optional<Book> getBookById(Long id) {
        return bookRepository.findById(id);
    }

    public Book createBook(Book book) {
        return bookRepository.save(book);
    }

    public Optional<Book> updateBook(Long id, Book newBook) {
        return
                bookRepository.findById(id).map(ex -> {
                    ex.setTitle(newBook.getTitle());
                    ex.setAuthor(newBook.getAuthor());
                    ex.setYears(newBook.getYears());
                    ex.setGenre(newBook.getGenre());
                    return bookRepository.save(ex);
                });
    }

    public boolean deleteBook(Long id) {
        return bookRepository.findById(id).map(book ->{bookRepository.delete(book);
        return true;
        }).orElse(false);
    }
}
