package com.demo.atm_backend;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

    @Autowired
    private BookRepository repo;

    public List<BookModel> getAllBooks() {
        return repo.findAll();
    }

    public BookModel getByTitle(String title) {
        return repo.findByTitle(title);
    }

    public BookModel getBookById(long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found"));
    }

    public BookModel save(BookModel book) {
        return repo.save(book);
    }

    public BookModel updateBook(long id, BookModel updatedBook) {
        BookModel isThere = getBookById(id);
        isThere.setTitle(updatedBook.getTitle());
        isThere.setAuthor(updatedBook.getAuthor());
        isThere.setDescription(updatedBook.getDescription());
        isThere.setPrice(updatedBook.getPrice());
        return repo.save(isThere);
    }

    public void deleteBook(long id) {
        repo.deleteById(id);
    }
}
