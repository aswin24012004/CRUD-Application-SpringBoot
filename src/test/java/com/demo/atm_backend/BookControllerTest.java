package com.demo.atm_backend;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import java.util.Arrays;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

@WebMvcTest(BookController.class)
class BookControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private BookService service;

    @Test
    void testCreateBook() throws Exception {
        BookModel book = new BookModel(1, "Spring Boot Guide", "John Doe", "Intro", 499.99);
        when(service.save(any(BookModel.class))).thenReturn(book);

        mockMvc.perform(MockMvcRequestBuilders.post("/api/book")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"title\":\"Spring Boot Guide\",\"author\":\"John Doe\",\"description\":\"Intro\",\"price\":499.99}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("Spring Boot Guide"))
                .andExpect(jsonPath("$.author").value("John Doe"));
    }

    @Test
    void testGetAllBooks() throws Exception {
        BookModel book1 = new BookModel(1, "Book1", "Author1", "Desc1", 100);
        BookModel book2 = new BookModel(2, "Book2", "Author2", "Desc2", 200);
        when(service.getAllBooks()).thenReturn(Arrays.asList(book1, book2));

        mockMvc.perform(MockMvcRequestBuilders.get("/api/book"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].title").value("Book1"))
                .andExpect(jsonPath("$[1].title").value("Book2"));
    }

    @Test
    void testGetBookById() throws Exception {
        BookModel book = new BookModel(1, "Book1", "Author1", "Desc1", 100);
        when(service.getBookById(1L)).thenReturn(book);

        mockMvc.perform(MockMvcRequestBuilders.get("/api/book/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("Book1"))
                .andExpect(jsonPath("$.author").value("Author1"));
    }

    @Test
    void testUpdateBook() throws Exception {
        BookModel updated = new BookModel(1, "Updated Title", "Updated Author", "Updated Desc", 200);
        when(service.updateBook(eq(1L), any(BookModel.class))).thenReturn(updated);

        mockMvc.perform(MockMvcRequestBuilders.put("/api/book/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"title\":\"Updated Title\",\"author\":\"Updated Author\",\"description\":\"Updated Desc\",\"price\":200}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("Updated Title"))
                .andExpect(jsonPath("$.author").value("Updated Author"));
    }

    @Test
    void testDeleteBook() throws Exception {
        doNothing().when(service).deleteBook(1L);

        mockMvc.perform(MockMvcRequestBuilders.delete("/api/book/1"))
                .andExpect(status().isOk());

        verify(service, times(1)).deleteBook(1L);
    }
}
