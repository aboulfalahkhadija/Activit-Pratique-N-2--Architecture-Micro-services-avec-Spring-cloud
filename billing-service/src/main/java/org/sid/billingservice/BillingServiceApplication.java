package org.sid.billingservice;

import org.sid.billingservice.entities.Bill;
import org.sid.billingservice.entities.ProductItem;
import org.sid.billingservice.feign.CustomerRestClient;
import org.sid.billingservice.feign.ProductItemRestClient;
import org.sid.billingservice.models.Customer;
import org.sid.billingservice.models.Product;
import org.sid.billingservice.repositories.BillRepository;
import org.sid.billingservice.repositories.ProductItemRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;
import org.springframework.hateoas.PagedModel;

import java.util.Date;
import java.util.Random;

@SpringBootApplication
@EnableFeignClients
public class BillingServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(BillingServiceApplication.class, args);
    }

    @Bean
    CommandLineRunner start(BillRepository billRepository,
                            ProductItemRepository productItemRepository,
                            CustomerRestClient customerRestClient,
                            ProductItemRestClient productItemRestClient) {
        return args -> {
            try {
                Customer customer = customerRestClient.getCustomerById(1L);
                if (customer != null) {
                    Bill bill = billRepository.save(Bill.builder()
                            .billingDate(new Date())
                            .customerId(customer.getId())
                            .build());

                    PagedModel<Product> productPagedModel = productItemRestClient.allProducts();
                    if (productPagedModel != null && productPagedModel.getContent() != null) {
                        productPagedModel.getContent().forEach(p -> {
                            ProductItem productItem = ProductItem.builder()
                                    .price(p.getPrice())
                                    .quantity(1 + new Random().nextInt(10))
                                    .productId(p.getId())
                                    .bill(bill)
                                    .build();
                            productItemRepository.save(productItem);
                        });
                    }
                }
            } catch (Exception e) {
                // If remote services are not yet started at initialization, seed fallback bills
                System.out.println("Customer or Inventory service not yet reachable: " + e.getMessage());
                Bill bill1 = billRepository.save(Bill.builder().billingDate(new Date()).customerId(1L).build());
                productItemRepository.save(ProductItem.builder().productId(1L).price(7800.0).quantity(2).bill(bill1).build());
                productItemRepository.save(ProductItem.builder().productId(2L).price(1200.0).quantity(1).bill(bill1).build());

                Bill bill2 = billRepository.save(Bill.builder().billingDate(new Date()).customerId(2L).build());
                productItemRepository.save(ProductItem.builder().productId(3L).price(3200.0).quantity(3).bill(bill2).build());
            }
        };
    }
}
