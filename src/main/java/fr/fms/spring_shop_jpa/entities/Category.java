package fr.fms.spring_shop_jpa.entities;

import java.util.Collection;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;              

@Entity
public class Category {                     

    // 1. les attributs
    @Id                                                   
    @GeneratedValue(strategy = GenerationType.IDENTITY)   
    private long id;
    private String name;

    @OneToMany(mappedBy = "category") //veut dire « une (One) catégorie pour plusieurs (Many) articles » ; une catégorie a une collection (un groupe) d'articles
    //Ma liste articles, ce n'est pas un nouveau lien. C'est le même que celui que j ai déjà dans Article, dans l'attribut qui s'appelle category. Va regarder là-bas.
    private Collection<Article> articles;


    // 2. le constructeur vide (obligatoire pour JPA)
    public Category() {                      
    }

    // 3. le constructeur avec paramètres (sans l'id : c'est la base qui le choisit)
   public Category(String name) {
        this.name = name;
    }

   public long getId() {
    return id;
   }

   public String getName() {
    return name;
   }

   public void setName(String name) {
    this.name = name;
   }

   @Override
   public String toString() {
    return "Category [id=" + id + ", name=" + name + "]";
   }

    
}

