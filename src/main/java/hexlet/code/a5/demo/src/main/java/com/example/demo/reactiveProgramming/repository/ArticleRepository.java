package com.example.demo.reactiveProgramming.repository;

import com.example.demo.reactiveProgramming.model.Article;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;


@Repository
public interface ArticleRepository extends ReactiveCrudRepository<Article,Long> {
    Mono<Article> findByName(String name);
}
