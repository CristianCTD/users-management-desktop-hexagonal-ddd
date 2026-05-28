package com.jcaa.usersmanagement.infrastructure;

import com.jcaa.usersmanagement.application.ArticleRepositoryPort;
import com.jcaa.usersmanagement.domain.Article;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class MySQLArticleRepositoryAdapter implements ArticleRepositoryPort {

    // Apunta a la base de datos local que creamos en tu MySQL
    private final String url = "jdbc:mysql://localhost:3306/inventario_mercancia";
    private final String user = "root";
    private final String password = "@Camjad0618";

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, user, password);
    }

    @Override
    public void save(Article article) {
        String sql = "INSERT INTO articles (id, name, width_meters, height_meters, price, is_insured) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, article.getId());
            stmt.setString(2, article.getName());
            stmt.setDouble(3, article.getWidthMeters());
            stmt.setDouble(4, article.getHeightMeters());
            stmt.setDouble(5, article.getPrice());
            stmt.setBoolean(6, article.isInsured());
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error al guardar el artículo en MySQL", e);
        }
    }

    @Override
    public Optional<Article> findById(String id) {
        String sql = "SELECT * FROM articles WHERE id = ?";
        try (Connection conn = getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    Article article = new Article(
                            rs.getString("id"),
                            rs.getString("name"),
                            rs.getDouble("width_meters"),
                            rs.getDouble("height_meters"),
                            rs.getDouble("price"),
                            rs.getBoolean("is_insured")
                    );
                    return Optional.of(article);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al buscar el artículo", e);
        }
        return Optional.empty();
    }

    @Override
    public List<Article> findAll() {
        List<Article> articles = new ArrayList<>();
        String sql = "SELECT * FROM articles";
        try (Connection conn = getConnection(); Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Article article = new Article(
                        rs.getString("id"),
                        rs.getString("name"),
                        rs.getDouble("width_meters"),
                        rs.getDouble("height_meters"),
                        rs.getDouble("price"),
                        rs.getBoolean("is_insured")
                );
                articles.add(article);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al listar los artículos", e);
        }
        return articles;
    }

    @Override
    public void update(Article article) {
        String sql = "UPDATE articles SET name = ?, width_meters = ?, height_meters = ?, price = ?, is_insured = ? WHERE id = ?";
        try (Connection conn = getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, article.getName());
            stmt.setDouble(2, article.getWidthMeters());
            stmt.setDouble(3, article.getHeightMeters());
            stmt.setDouble(4, article.getPrice());
            stmt.setBoolean(5, article.isInsured());
            stmt.setString(6, article.getId());
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error al actualizar el artículo", e);
        }
    }

    @Override
    public void deleteById(String id) {
        String sql = "DELETE FROM articles WHERE id = ?";
        try (Connection conn = getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error al eliminar el artículo", e);
        }
    }
}