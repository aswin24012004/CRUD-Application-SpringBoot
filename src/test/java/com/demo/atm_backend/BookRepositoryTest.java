package com.demo.atm_backend;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

@DataJpaTest
class BookRepositoryTest {

    @Autowired
    private BookRepository repo;

    @Test
    void testSaveAndFindById() {
        BookModel book = new BookModel(0, "Spring Boot Guide", "John", "Intro to Spring Boot", 499.99);
        BookModel saved = repo.save(book);

        assertNotNull(saved.getId());
        assertEquals("Spring Boot Guide", saved.getTitle());

        BookModel foundBook = repo.findById(saved.getId()).orElse(null);
        assertNotNull(foundBook);
        assertEquals("John", foundBook.getAuthor());
    }

    @Test
    void testFindByTitle() {
        BookModel book = new BookModel(0, "JUnit", "test", "Testing with JUnit", 299.99);
        repo.save(book);

        BookModel found = repo.findByTitle("JUnit");

        assertNotNull(found);
        assertEquals("test", found.getAuthor());
        assertEquals(299.99, found.getPrice());
    }

    @Test
    void testDeleteBook() {
        BookModel book = new BookModel(0, "Mockito Basics", "Tester", "Mocking in Java", 199.99);
        BookModel saved = repo.save(book);

        repo.deleteById(saved.getId());

        assertFalse(repo.findById(saved.getId()).isPresent());
    }
}
