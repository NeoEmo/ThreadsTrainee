package com.example.demo;

import com.example.demo.reactiveProgramming.repository.ArticleRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webtestclient.autoconfigure.AutoConfigureWebTestClient;
import org.springframework.http.MediaType;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.springframework.test.web.reactive.server.WebTestClient;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import reactor.test.StepVerifier;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;


@SpringBootTest
@AutoConfigureWebTestClient
@Testcontainers
public class AppTest {
    @Autowired
    private WebTestClient webTestClient;

    @Autowired
    private ArticleRepository articleRepository;

    @Container
    private static final PostgreSQLContainer<?> database =
            new PostgreSQLContainer<>("postgres")
                    .withDatabaseName("dbname")
                    .withUsername("sa")
                    .withPassword("sa")
                    .withInitScript("init.sql");

    @DynamicPropertySource
    public static void properties(DynamicPropertyRegistry registry) {
          // Это свойства оказываются тоже для JDBC
//        registry.add("spring.datasource.url", database::getJdbcUrl);
//        registry.add("spring.datasource.username", database::getUsername);
//        registry.add("spring.datasource.password", database::getPassword);

        // Свойства для R2DBC

        String r2dbcUrl = "r2dbc:postgresql://" + database.getHost() + ":" + database.getMappedPort(5432) + "/" + database.getDatabaseName();

        registry.add("spring.r2dbc.url", () -> r2dbcUrl);
        registry.add("spring.r2dbc.username", database::getUsername);
        registry.add("spring.r2dbc.password", database::getPassword);
        registry.add("spring.sql.init.mode", () -> "never");
    }

    @BeforeEach
    public void setup() {
        // Вариант с JDBC
        // articleRepository.deleteAll();

        // Вариант с R2DBC
        articleRepository.deleteAll().block();
    }

    @Test
    void testCreateArticle() throws Exception {
          // Как бы это работало при JDBC, но у нас R2DBC
//
//        var response = mockMvc.perform(post("/api/articles")
//                .contentType(MediaType.APPLICATION_JSON)
//                .content("{\"name\": \"hello\", \"slug\": \"hello\"}"))
//                .andReturn()
//                .getResponse();
//        assertThat(response.getStatus()).isEqualTo(201);
//        var article = articleRepository.findByName("hello").switchIfEmpty(
//                        Mono.error(new ResourceNotFoundException("Article with name: \"hello\" not found" )))
//                .block();
//
//        assertThat(article).isNotNull();
//        assertThat(article.getName()).isEqualTo("hello");
//        assertThat(article.getSlug()).isEqualTo("hello");

        // Вариант с R2DBC

        webTestClient.post().uri("/api/articles")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue("{\"name\": \"hello\", \"slug\": \"hello\"}")
                .exchange()
                .expectStatus().isCreated()
                .expectBody()
                .jsonPath("$.name").isEqualTo("hello");

        // Проверка БД через StepVerifier (реактивный способ)
        StepVerifier.create(articleRepository.findByName("hello"))
                .assertNext(article -> {
                    assertThat(article.getName()).isEqualTo("hello");
                    assertThat(article.getSlug()).isEqualTo("hello");
                })
                .verifyComplete();
    }
}
