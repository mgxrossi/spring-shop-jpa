package fr.fms.spring_shop_jpa.dao;

import fr.fms.spring_shop_jpa.entities.Article;
import fr.fms.spring_shop_jpa.entities.Category; //Je vais utiliser la classe Category, qui se trouve dans le dossier entities

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository; //Je vais utiliser JpaRepository, qui vient de Spring Data

public interface CategoryRepository extends JpaRepository<Category, Long>{

    List<Category> findAllByOrderByNameAsc(); 
     //renvoie une liste de catégories
                   //toutes, triées par nom, de A à Z
                                        //aucun paramètre, on ne filtre rien

    List<Category> findAllByOrderByNameDesc();
}
