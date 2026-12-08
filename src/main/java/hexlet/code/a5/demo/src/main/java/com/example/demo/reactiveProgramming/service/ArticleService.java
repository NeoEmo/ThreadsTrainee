package com.example.demo.reactiveProgramming.service;

import com.example.demo.reactiveProgramming.exception.ResourceNotFoundException;
import com.example.demo.reactiveProgramming.model.Article;
import com.example.demo.reactiveProgramming.repository.ArticleRepository;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class ArticleService {
    private final ArticleRepository articleRepository;

    public ArticleService(ArticleRepository articleRepository) {
        this.articleRepository = articleRepository;
    }

    public Flux<Article> findAll() {
        return articleRepository.findAll();
    }

    public Mono<Article> findById(Long id) {
        return articleRepository.findById(id).switchIfEmpty(Mono.error(
                new ResourceNotFoundException("Article with id " + id + " not found")));
    }

    public Mono<Article> create(Article article) {
        return articleRepository.save(article);
    }

    public Mono<Article> update(Article article, Long id) {
        return articleRepository.findById(id).switchIfEmpty(Mono.error(
                new ResourceNotFoundException("Article with id " + id + " not found")))
                .flatMap(a -> {
                    if (article.getName() != null && !article.getName().isEmpty()) {
                        a.setName(article.getName());
                    }

                    if (article.getSlug() != null && !article.getSlug().isEmpty()) {
                        a.setSlug(article.getSlug());
                    }

                    return articleRepository.save(a);
                });
    }

    public Mono<Void> delete(Long id) {
        return articleRepository.existsById(id)
                .flatMap(exists -> {
                    if (!exists) {
                        return Mono.error(new ResourceNotFoundException("Article with id " + id + " not found"));
                    }
                    return articleRepository.deleteById(id);
                });
    }
}
