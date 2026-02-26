package com.demo.atm_backend;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

class BookServiceTest {

    @InjectMocks
    private BookService service;

    @Mock
    private BookRepository repo;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testShouldSaveBook() {
        BookModel book = new BookModel(1, "title", "author", "description", 500);
        when(repo.save(book)).thenReturn(book);

        BookModel result = service.save(book);

        assertEquals("title", result.getTitle());
        assertEquals("author", result.getAuthor());
        assertEquals(500, result.getPrice());
        verify(repo, times(1)).save(book);
    }

    @Test
    void testGetAllBooks() {
        BookModel book1 = new BookModel(1, "title1", "author1", "desc1", 100);
        BookModel book2 = new BookModel(2, "title2", "author2", "desc2", 200);
        when(repo.findAll()).thenReturn(Arrays.asList(book1, book2));

        List<BookModel> result = service.getAllBooks();

        assertEquals(2, result.size());
        verify(repo, times(1)).findAll();
    }

    @Test
    void testGetBookById() {
        BookModel book = new BookModel(1, "title", "author", "desc", 300);
        when(repo.findById(1L)).thenReturn(Optional.of(book));

        BookModel result = service.getBookById(1L);

        assertEquals("title", result.getTitle());
        verify(repo, times(1)).findById(1L);
    }

    @Test
    void testGetBookByIdNotFound() {
        when(repo.findById(99L)).thenReturn(Optional.empty());

        RuntimeException ex = assertThrows(RuntimeException.class, () -> service.getBookById(99L));
        assertEquals("Book not found", ex.getMessage());
    }

    @Test
    void testGetByTitle() {
        BookModel book = new BookModel(1, "Spring Boot", "John", "desc", 400);
        when(repo.findByTitle("Spring Boot")).thenReturn(book);

        BookModel result = service.getByTitle("Spring Boot");

        assertEquals("Spring Boot", result.getTitle());
        verify(repo, times(1)).findByTitle("Spring Boot");
    }

    @Test
    void testUpdateBook() {
        BookModel isThere = new BookModel(1, "Old Title", "Old Author", "Old Desc", 100);
        BookModel updatedBook = new BookModel(1, "New Title", "New Author", "New Desc", 200);

        when(repo.findById(1L)).thenReturn(Optional.of(isThere));
        when(repo.save(isThere)).thenReturn(updatedBook);

        BookModel result = service.updateBook(1L, updatedBook);

        assertEquals("New Title", result.getTitle());
        assertEquals("New Author", result.getAuthor());
        assertEquals(200, result.getPrice());
        verify(repo, times(1)).findById(1L);
        verify(repo, times(1)).save(isThere);
    }

    @Test
    void testDeleteBook() {
        doNothing().when(repo).deleteById(1L);

        service.deleteBook(1L);

        verify(repo, times(1)).deleteById(1L);
    }
}

