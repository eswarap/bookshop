package com.wovenshop.catalogsvc;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.reactive.server.WebTestClient;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.client.MockMvcWebTestClient;

import com.wovenshop.catalogsvc.domain.Book;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureMockMvc 
class CatalogServiceApplicationTests {

	@Autowired 
	MockMvc mockMvc;

    WebTestClient webTestClient;

	@BeforeEach
    void setUp() {
        webTestClient = MockMvcWebTestClient.bindTo(mockMvc).build();
    }
	
	@Test 
	void whenPostRequestThenBookCreated(){
		var expectedBook = new Book("1234567892", "Spring Boot 2.0", "John Doe", 29.99);

		webTestClient.post().uri("/books").bodyValue(expectedBook).exchange()
		.expectBody(Book.class).value(actualBook -> {
			// Add assertions here
			assertThat(actualBook.isbn()).isEqualTo(expectedBook.isbn());
			assertThat(actualBook.title()).isEqualTo(expectedBook.title());
			assertThat(actualBook.author()).isEqualTo(expectedBook.author());
			assertThat(actualBook.price()).isEqualTo(expectedBook.price());
		});
	}
}
