package com.jcaa.usersmanagement;

import com.jcaa.usersmanagement.application.ArticleService;
import com.jcaa.usersmanagement.domain.Article;
import com.jcaa.usersmanagement.infrastructure.MySQLArticleRepositoryAdapter;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
    MySQLArticleRepositoryAdapter repositoryAdapter = new MySQLArticleRepositoryAdapter();
    ArticleService articleService = new ArticleService(repositoryAdapter);

    Scanner scanner = new Scanner(System.in);

    while (true) {
      System.out.println("\n=================================================");
      System.out.println("   SISTEMA DE GESTIÓN: INVENTARIO DE MERCANCÍA   ");
      System.out.println("=================================================");
      System.out.println("1. Crear Artículo (C)");
      System.out.println("2. Consultar Artículo por ID (R)");
      System.out.println("3. Listar Todos los Artículos (L)");
      System.out.println("4. Actualizar Artículo (U)");
      System.out.println("5. Eliminar Artículo (D)");
      System.out.println("6. Salir del Sistema");
      System.out.print("Seleccione una opción: ");

      int opcion = leerEntero(scanner);

      if (opcion == 6) {
        System.out.println("Cerrando el sistema... ¡Hasta luego!");
        break;
      }

      switch (opcion) {
        case 1:
          System.out.println("\n--- CREAR NUEVO ARTÍCULO ---");
          System.out.print("Ingrese el código único (ID): ");
          String id = scanner.nextLine();
          System.out.print("Ingrese descripción/nombre del artículo: ");
          String name = scanner.nextLine();
          System.out.print("Ingrese ancho (en metros): ");
          double width = leerDouble(scanner);
          System.out.print("Ingrese alto (en metros): ");
          double height = leerDouble(scanner);
          System.out.print("Ingrese precio del artículo: ");
          double price = leerDouble(scanner);
          System.out.print("¿Cuenta con seguro? (S/N): ");
          boolean isInsured =
                  scanner.nextLine().trim().equalsIgnoreCase("S");

          try {
            Article nuevo = new Article(id, name, width, height, price, isInsured);
            articleService.createArticle(nuevo);
            System.out.println(">> ¡Éxito! Artículo registrado en la base de datos.");
          } catch (Exception e) {
            System.out.println(">> Error: " + e.getMessage());
          }
          break;

        case 2:
          System.out.println("\n--- CONSULTAR ARTÍCULO ---");
          System.out.print("Ingrese el ID del artículo a buscar: ");
          String buscarId = scanner.nextLine();
          Optional<Article> art = articleService.getArticleById(buscarId);

          if (art.isPresent()) {
            Article a = art.get();
            System.out.println("\n[Artículo Encontrado]");
            System.out.println("ID: " + a.getId());
            System.out.println("Descripción: " + a.getName());
            System.out.println("Dimensiones: " + a.getWidthMeters() + "m x " + a.getHeightMeters() + "m");
            System.out.println("Precio: $" + a.getPrice());
            System.out.println("Asegurado: " + (a.isInsured() ? "SÍ" : "NO"));
          } else {
            System.out.println(">> El artículo con ID '" + buscarId + "' no existe en el sistema.");
          }
          break;

        case 3:
          System.out.println("\n--- REPORTE GENERAL DE INVENTARIO ---");
          List<Article> lista = articleService.getAllArticles();
          if (lista.isEmpty()) {
            System.out.println("No hay artículos registrados actualmente.");
          } else {
            System.out.println("---------------------------------------------------------------------------------");
            for (Article a : lista) {
              System.out.printf("ID: %-6s | %-20s | Dim: %.2fx%.2fm | Precio: $%-8.2f | Asegurado: %s%n",
                      a.getId(), a.getName(), a.getWidthMeters(), a.getHeightMeters(), a.getPrice(), (a.isInsured() ? "SÍ" : "NO"));
            }
            System.out.println("---------------------------------------------------------------------------------");
          }
          break;

        case 4:
          System.out.println("\n--- ACTUALIZAR DATOS DE ARTÍCULO ---");
          System.out.print("Ingrese el ID del artículo a modificar: ");
          String updId = scanner.nextLine();

          if (articleService.getArticleById(updId).isEmpty()) {
            System.out.println(">> El artículo no existe.");
            break;
          }

          System.out.print("Nuevo nombre/descripción: ");
          String newName = scanner.nextLine();
          System.out.print("Nuevo ancho (metros): ");
          double newWidth = leerDouble(scanner);
          System.out.print("Nuevo alto (metros): ");
          double newHeight = leerDouble(scanner);
          System.out.print("Nuevo precio: ");
          double newPrice = leerDouble(scanner);
          System.out.print("¿Está asegurado? (true/false): ");
          boolean newInsured = Boolean.parseBoolean(scanner.nextLine());

          try {
            Article actualizado = new Article(updId, newName, newWidth, newHeight, newPrice, newInsured);
            articleService.updateArticle(actualizado);
            System.out.println(">> ¡Éxito! El artículo fue modificado correctamente.");
          } catch (Exception e) {
            System.out.println(">> Error: " + e.getMessage());
          }
          break;

        case 5:
          System.out.println("\n--- ELIMINAR ARTÍCULO ---");
          System.out.print("Ingrese el ID del artículo a dar de baja: ");
          String delId = scanner.nextLine();
          try {
            articleService.deleteArticleById(delId);
            System.out.println(">> ¡Éxito! Artículo eliminado correctamente de la base de datos.");
          } catch (Exception e) {
            System.out.println(">> Error: " + e.getMessage());
          }
          break;

        default:
          System.out.println(">> Opción no válida. Intente de nuevo.");
      }
    }
  }

  private static int leerEntero(Scanner scanner) {
    try {
      return Integer.parseInt(scanner.nextLine());
    } catch (NumberFormatException e) {
      return -1;
    }
  }

  private static double leerDouble(Scanner scanner) {
    try {
      return Double.parseDouble(scanner.nextLine());
    } catch (NumberFormatException e) {
      return 0.0;
    }
  }
}