package net.temri.produitservice;

import net.temri.produitservice.entities.Product;
import net.temri.produitservice.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class ProduitServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(ProduitServiceApplication.class, args);
    }

    @Bean
    CommandLineRunner runner(ProductRepository repository) {
        return args -> {
            repository.save(new Product(
                    null,
                    "MacBook Pro",
                    "Ordinateur portable Apple haut de gamme",
                    22000.00,
                    "MAD",
                    10
            ));

            repository.save(new Product(
                    null,
                    "iPhone 15",
                    "Smartphone Apple dernière génération",
                    12000.00,
                    "MAD",
                    15
            ));

            repository.save(new Product(
                    null,
                    "Samsung Galaxy",
                    "Smartphone Samsung dernier modèle",
                    8000.00,
                    "MAD",
                    20
            ));
        };
    }
}


