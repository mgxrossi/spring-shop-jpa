package fr.fms.spring_shop_jpa.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;   // ← NOUVEAU
import jakarta.persistence.GenerationType;   // ← NOUVEAU
import jakarta.persistence.Id;               // ← NOUVEAU
import jakarta.persistence.ManyToOne;

@Entity
public class Article {                       // ← CHANGÉ : singulier

    // 1. les attributs
    @Id                                                   // ← NOUVEAU
    @GeneratedValue(strategy = GenerationType.IDENTITY)   // ← NOUVEAU
    private long id;

    private String description;
    private String brand;
    private double price;

    @ManyToOne
    private Category category;

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    // 2. le constructeur vide (obligatoire pour JPA)
    public Article() {                       // ← CHANGÉ : même nom que la classe
    }

    // 3. le constructeur avec paramètres (sans l'id : c'est la base qui le choisit)
    public Article(String description, String brand, double price) {   // ← CHANGÉ
        this.description = description;
        this.brand = brand;
        this.price = price;
    }

    //nouveau constructeur avec catégorie en plus
    public Article(String description, String brand, double price, Category category) {
        this.description = description;
        this.brand = brand;
        this.price = price;
        this.category = category;
    }

    public long getId() {
        return id;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "Article [id=" + id + ", description=" + description + ", brand=" + brand + ", price=" + price + "]";
    }

}