package org.sid.inventoryservice;

import org.sid.inventoryservice.entities.Product;
import org.sid.inventoryservice.repositories.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.data.rest.core.config.RepositoryRestConfiguration;

import java.util.List;

@SpringBootApplication
public class InventoryServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(InventoryServiceApplication.class, args);
    }

    @Bean
    CommandLineRunner start(ProductRepository productRepository,
                            RepositoryRestConfiguration restConfiguration) {
        return args -> {
            restConfiguration.exposeIdsFor(Product.class);

            productRepository.saveAll(List.of(
                    Product.builder().name("Computer Desk").price(7800.0).quantity(12).build(),
                    Product.builder().name("Printer Laser").price(1200.0).quantity(10).build(),
                    Product.builder().name("Smartphone 5G").price(3200.0).quantity(25).build(),
                    Product.builder().name("Screen 4K 27''").price(2100.0).quantity(8).build()
            ));

            productRepository.findAll().forEach(product -> {
                System.out.println(product.toString());
            });
        };
    }
}
