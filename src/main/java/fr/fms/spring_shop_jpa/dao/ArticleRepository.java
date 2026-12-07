package fr.fms.spring_shop_jpa.dao; //L'adresse du fichier : il est rangé dans le dossier dao

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository; //Je vais utiliser JpaRepository, qui vient de Spring Data

import fr.fms.spring_shop_jpa.entities.Article; //Je vais utiliser la classe Article, qui se trouve dans le dossier entities

public interface ArticleRepository extends JpaRepository<Article, Long> {
    //c'est une interface : une liste de promesses, pas du code ; elle hérite de tout ce que sait faire JpaRepository
    //l'entité qu'elle gère : des Article ; le type de l'id d'Article : Long
    List<Article> findByBrand(String brand);

    List<Article> findByDescription(String description);
    //Menu : String description = « cette méthode attend un texte »
    //Spring renvoie une liste, même s'il n'y a qu'un seul résultat. Comme ça, pas besoin de « boîte » Optional ici

    Article[] findByCategory_Id(long id);

    List<Article> findByDescriptionContainsAndPriceGreaterThan(String description, double price);
}