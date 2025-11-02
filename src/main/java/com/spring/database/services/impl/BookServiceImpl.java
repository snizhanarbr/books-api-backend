package com.spring.database.services.impl;

import com.spring.database.domain.entities.BookEntity;
import com.spring.database.repositories.BookRepository;
import com.spring.database.services.BookService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class BookServiceImpl implements BookService {

    private BookRepository bookRepository;

    public BookServiceImpl(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }
    @Override
    public BookEntity createUpdateBook(String isbn, BookEntity book) {
        book.setIsbn(isbn);
        return bookRepository.save(book);
    }

    @Override
    public Page<BookEntity> findAll(Pageable pageable) {
        return bookRepository.findAll(pageable);
    }

    @Override
    public Page<BookEntity> findAll(String isbn, Pageable pageable) {
        return bookRepository.findByIsbn(isbn, pageable);
    }

    @Override
    public Optional<BookEntity> findOne(String isbn) {
        return bookRepository.findById(isbn);
    }

    @Override
    public boolean isExists(String isbn) {
        return bookRepository.existsById(isbn);
    }

    @Override
    public BookEntity partialUpdate(String isbn, BookEntity bookEntity) {
        bookEntity.setIsbn(isbn);

        return bookRepository.findById(isbn).map(existingBook -> {
            Optional.ofNullable(bookEntity.getTitle()).ifPresent(existingBook::setTitle);
            Optional.ofNullable(bookEntity.getDescription()).ifPresent(existingBook::setDescription);  // NEW
            Optional.ofNullable(bookEntity.getYear()).ifPresent(existingBook::setYear);  // NEW
            return bookRepository.save(existingBook);
        }).orElseThrow(() -> new RuntimeException("Book does not exist"));
    }

    @Override
    public void delete(String isbn) {
        System.out.println("Attempting to delete book with ISBN: " + isbn);

        // Спосіб 1: Спочатку знайдемо книгу і від'єднаємо автора
        Optional<BookEntity> bookOptional = bookRepository.findById(isbn);
        if (bookOptional.isPresent()) {
            BookEntity book = bookOptional.get();

            // Від'єднайте автора перед видаленням (це важливо!)
            book.setAuthorEntity(null);
            bookRepository.save(book);

            // Тепер видаліть книгу
            bookRepository.deleteById(isbn);
            System.out.println("Book deleted successfully: " + isbn);
        } else {
            System.out.println("Book not found with ISBN: " + isbn);
            throw new RuntimeException("Book not found with ISBN: " + isbn);
        }
    }
}
