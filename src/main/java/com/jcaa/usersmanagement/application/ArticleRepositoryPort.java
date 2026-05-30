package com.jcaa.usersmanagement.application;

import com.jcaa.usersmanagement.domain.Article;
import java.util.List;
import java.util.Optional;

public interface ArticleRepositoryPort {

    void save(Article article);

    Optional<Article> findById(String id);

    List<Article> findAll();

    void update(Article article);

    void deleteById(String id);
}