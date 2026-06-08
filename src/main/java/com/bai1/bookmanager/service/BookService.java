package com.bai1.bookmanager.service;

import com.bai1.bookmanager.exception.BookNotFoundException;
import com.bai1.bookmanager.model.Book;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class BookService {
    private final List<Book> books = new ArrayList<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public BookService() {
        // Mock dữ liệu ban đầu
        books.add(new Book(idGenerator.getAndIncrement(), "Lập trình Java căn bản", "Rikkei Academy", 120000.0));
        books.add(new Book(idGenerator.getAndIncrement(), "Spring Boot nâng cao", "Senior Dev", 250000.0));
    }

    public List<Book> getAllBooks() {
        return books;
    }

    public Book getBookById(Long id) {
        return books.stream()
                .filter(book -> book.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new BookNotFoundException("Không tìm thấy sách có ID: " + id));
    }

    public Book createBook(Book book) {
        if (book.getTitle() == null || book.getTitle().isEmpty() || book.getPrice() == null) {
            throw new IllegalArgumentException("Dữ liệu sách không hợp lệ");
        }
        book.setId(idGenerator.getAndIncrement());
        books.add(book);
        return book;
    }

    public Book updateBook(Long id, Book updatedBook) {
        Book existingBook = getBookById(id);
        if (updatedBook.getTitle() == null || updatedBook.getTitle().isEmpty() || updatedBook.getPrice() == null) {
            throw new IllegalArgumentException("Dữ liệu cập nhật không hợp lệ");
        }
        existingBook.setTitle(updatedBook.getTitle());
        existingBook.setAuthor(updatedBook.getAuthor());
        existingBook.setPrice(updatedBook.getPrice());
        return existingBook;
    }

    public void deleteBook(Long id) {
        Book book = getBookById(id);
        books.remove(book);
    }
}