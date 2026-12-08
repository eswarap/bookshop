package com.wovenshop.catalogsvc;

import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import com.wovenshop.catalogsvc.controller.BookController;
import com.wovenshop.catalogsvc.domain.BookNotFoundException;
import com.wovenshop.catalogsvc.domain.BookService;

@WebMvcTest (BookController.class)
public class BookControllerMvcTests {

    @Autowired 
    MockMvc mockMvc;

    @MockitoBean 
    BookService bookService;

    @Test 
    void whenBookNotExistingThenThrowNotFound() throws Exception {
        String isbn = "1234567891234";
        given(bookService.viewBookDetails(isbn)).willThrow(new BookNotFoundException(isbn));
        mockMvc.perform(get("/books/" + isbn)).andExpect(status().isNotFound());
    }

}
