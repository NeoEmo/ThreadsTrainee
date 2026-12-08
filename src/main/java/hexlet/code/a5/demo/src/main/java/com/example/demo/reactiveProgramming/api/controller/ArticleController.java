package com.example.demo.reactiveProgramming.api.controller;

import com.example.demo.reactiveProgramming.model.Article;
import com.example.demo.reactiveProgramming.service.ArticleService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.net.URI;

@RestController
@RequestMapping("/api/articles")
public class ArticleController {
    private final ArticleService articleService;

    public ArticleController(ArticleService articleService) {
        this.articleService = articleService;
    }

    @GetMapping
    public Flux<Article> findAll() {
        return articleService.findAll();
    }

    @GetMapping("/{id}")
    public Mono<Article> findById(@PathVariable Long id) {
        return articleService.findById(id);
    }

    @PostMapping
    public Mono<ResponseEntity<Article>> create(@RequestBody Article article) {
        return articleService.create(article)
                .map(savedArticle -> ResponseEntity
                        .created(URI.create("/api/articles/" + savedArticle.getId()))
                        .body(savedArticle));
    }

    @RequestMapping(value = "/{id}", method = {RequestMethod.PUT, RequestMethod.PATCH})
    public Mono<Article> update(@PathVariable Long id, @RequestBody Article article) {
        return articleService.update(article, id);
    }

    @DeleteMapping("/{id}")
    public Mono<Void> delete(@PathVariable Long id) {
        return articleService.delete(id);
    }
}
