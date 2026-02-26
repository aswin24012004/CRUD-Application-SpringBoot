package com.demo.atm_backend;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class BookModelTest {

    @Test
    void testNoArgsConstructorAndSetters() {
        BookModel book = new BookModel();
        book.setId(1L);
        book.setTitle("Spring Boot Guide");
        book.setAuthor("John Doe");
        book.setDescription("Intro to Spring Boot");
        book.setPrice(499.99);

        assertEquals(1L, book.getId());
        assertEquals("Spring Boot Guide", book.getTitle());
        assertEquals("John Doe", book.getAuthor());
        assertEquals("Intro to Spring Boot", book.getDescription());
        assertEquals(499.99, book.getPrice());
    }

    @Test
    void testAllArgsConstructor() {
        BookModel book = new BookModel(1, "Spring Boot Guide", "John Doe", "Intro to Spring Boot", 499.99);

        assertEquals(1, book.getId());
        assertEquals("Spring Boot Guide", book.getTitle());
        assertEquals("John Doe", book.getAuthor());
        assertEquals("Intro to Spring Boot", book.getDescription());
        assertEquals(499.99, book.getPrice());
    }

    @Test
    void testUpdateFields() {
        BookModel book = new BookModel(1, "Old Title", "Old Author", "Old Desc", 100.0);

        book.setTitle("New Title");
        book.setAuthor("New Author");
        book.setDescription("New Desc");
        book.setPrice(200.0);

        assertEquals("New Title", book.getTitle());
        assertEquals("New Author", book.getAuthor());
        assertEquals("New Desc", book.getDescription());
        assertEquals(200.0, book.getPrice());
    }
}
