package com.jcaa.usersmanagement.application;

import com.jcaa.usersmanagement.domain.Article;
import java.util.List;
import java.util.Optional;

public class ArticleService {
    private final ArticleRepositoryPort articleRepository;

    public ArticleService(ArticleRepositoryPort articleRepository) {
        this.articleRepository = articleRepository;
    }

    public void createArticle(Article article) {
        if (articleRepository.findById(article.getId()).isPresent()) {
            throw new IllegalArgumentException("El artículo con código " + article.getId() + " ya existe.");
        }
        articleRepository.save(article);
    }

    public Optional<Article> getArticleById(String id) {
        return articleRepository.findById(id);
    }

    public List<Article> getAllArticles() {
        return articleRepository.findAll();
    }

    public void updateArticle(Article article) {
        if (articleRepository.findById(article.getId()).isEmpty()) {
            throw new IllegalArgumentException("No se puede actualizar. El artículo no existe.");
        }
        articleRepository.update(article);
    }

    public void deleteArticleById(String id) {
        if (articleRepository.findById(id).isEmpty()) {
            throw new IllegalArgumentException("No se puede eliminar. El artículo no existe.");
        }
        articleRepository.deleteById(id);
    }
}