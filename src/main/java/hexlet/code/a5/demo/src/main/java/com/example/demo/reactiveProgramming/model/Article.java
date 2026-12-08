package com.example.demo.reactiveProgramming.model;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

@Getter
@Setter
@NoArgsConstructor
@Table(name = "articles")
public class Article {
    @Id
    private Long id;

    private String name;

    private String slug;

    public Article(String name, String slug) {
        this.name = name;
        this.slug = slug;
    }
}
