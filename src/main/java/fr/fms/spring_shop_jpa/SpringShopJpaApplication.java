package fr.fms.spring_shop_jpa;

import java.util.Optional;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import fr.fms.spring_shop_jpa.dao.ArticleRepository;
import fr.fms.spring_shop_jpa.dao.CategoryRepository;
import fr.fms.spring_shop_jpa.entities.Article;
import fr.fms.spring_shop_jpa.entities.Category;

@SpringBootApplication
public class SpringShopJpaApplication implements CommandLineRunner {

	private final ArticleRepository articleRepository;  //le type (avec majuscule) puis le nom de la variable (avec minuscule)
                       //final : une fois reçus, on ne les change plus
    private final CategoryRepository categoryRepository;

	public SpringShopJpaApplication(ArticleRepository articleRepository,
                                    CategoryRepository categoryRepository) {
    this.articleRepository = articleRepository;
    this.categoryRepository = categoryRepository;
    }
    //C'est un constructeur, comme dans Article. Spring le voit et apporte les magasiniers tout seul

	public static void main(String[] args) {
		SpringApplication.run(SpringShopJpaApplication.class, args);
	}

      @Override
public void run(String... args) {

       // 1. Créer les catégories (et garder le "reçu" dans une variable)
    // Category smartphone = categoryRepository.save(new Category("Smartphone")); 
    // Category tablet = categoryRepository.save(new Category("Tablette")); //on fabrique une catégorie « Tablette ». Elle n'a pas encore d'id
    //                                     //l'employé la range dans la base. MariaDB lui donne un id, ici 2 ;
             //on garde la catégorie rangée (avec son id) dans une variable tablet                                    
    // Category pc = categoryRepository.save(new Category("pc"));

         // 2. Créer les articles AVEC leur catégorie (4e paramètre)
    // articleRepository.save(new Article("GalaxyS42", "Samsung", 1000, smartphone));
    // articleRepository.save(new Article("iPhone 28,5 Perfect Pro Max Super", "Apple", 2000, smartphone));
    // articleRepository.save(new Article("SpaceTab", "Samsung", 100, tablet));
        //on fabrique un article avec le constructeur à 4 paramètres. Le dernier, tablet, c'est la variable de la partie 1
       //articleRepository.save(...) : l'employé le range dans la base
       //Au moment du save, Hibernate regarde l'id de tablet (2) et l'écrit dans la colonne category_id de l'article. C'est comme ça que le lien se fait tout seul
    // articleRepository.save(new Article("ePad", "Apple", 99, tablet));
    // articleRepository.save(new Article("R510", "Asus", 2000, pc));
    // articleRepository.save(new Article("F2200X", "MSI", 1000, pc));

    System.out.println("--- Moyen 1 : findById ---");
Optional<Article> boite = articleRepository.findById(1L);
if (boite.isPresent()) {
    System.out.println(boite.get());
} else {
    System.out.println("Aucun article avec cet id");
}

System.out.println("--- Moyen 2 : findByDescription ---");
for (Article article : articleRepository.findByDescription("GalaxyS42")) {
    System.out.println(article);
}

System.out.println("--- Tous les articles : findAll ---");
for (Article article : articleRepository.findAll()) {
    System.out.println(article);
}

System.out.println("--- Les articles contenant telle description et dont le prix est plus élevé que ce nombre ---");
for (Article article : articleRepository.findByDescriptionContainsAndPriceGreaterThan("Perfect", 1999)) {
    System.out.println(article);
}

System.out.println("--- Trouver et supprimer un article s'il existe ---");
if (articleRepository.existsById(6L)) {
    articleRepository.deleteById(6L);
    System.out.println("Article supprimé");
} else {
    System.out.println("Cet article n'existe pas");
}

System.out.println("--- Exercice 1.5 : mettre à jour un article ---");

// Étape 1 : récupérer l'article n°1 (dans une "boîte")
Optional<Article> boite2 = articleRepository.findById(1L);

// Étape 2 : vérifier que la boîte est pleine
if (boite2.isPresent()) {

    // Étape 3a : sortir l'article de la boîte
    Article article = boite2.get();

    // Étape 3b : changer le prix avec le setter
    article.setPrice(900);

    // Étape 4 : enregistrer -> UPDATE, car l'article a déjà un id
    articleRepository.save(article);

    System.out.println("Article mis à jour : " + article);

} else {
    System.out.println("Cet article n'existe pas");
}

System.out.println("--- Catégories : ordre croissant ---");
for (Category category : categoryRepository.findAllByOrderByNameAsc()) {
    System.out.println(category.getName());
}

System.out.println("--- Catégories : ordre décroissant ---");
for (Category category : categoryRepository.findAllByOrderByNameDesc()) {
    System.out.println(category.getName());
}

}

}
