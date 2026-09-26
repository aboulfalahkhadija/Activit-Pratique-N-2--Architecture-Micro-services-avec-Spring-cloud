package org.sid.billingservice.web;

import org.sid.billingservice.entities.Bill;
import org.sid.billingservice.feign.CustomerRestClient;
import org.sid.billingservice.feign.ProductItemRestClient;
import org.sid.billingservice.models.Customer;
import org.sid.billingservice.models.Product;
import org.sid.billingservice.repositories.BillRepository;
import org.sid.billingservice.repositories.ProductItemRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collection;

@RestController
public class BillRestController {

    private final BillRepository billRepository;
    private final ProductItemRepository productItemRepository;
    private final CustomerRestClient customerRestClient;
    private final ProductItemRestClient productItemRestClient;

    public BillRestController(BillRepository billRepository,
                              ProductItemRepository productItemRepository,
                              CustomerRestClient customerRestClient,
                              ProductItemRestClient productItemRestClient) {
        this.billRepository = billRepository;
        this.productItemRepository = productItemRepository;
        this.customerRestClient = customerRestClient;
        this.productItemRestClient = productItemRestClient;
    }

    @GetMapping("/fullBill/{id}")
    public Bill getBill(@PathVariable(name = "id") Long id) {
        Bill bill = billRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(String.format("Bill %s not found", id)));

        Customer customer = customerRestClient.getCustomerById(bill.getCustomerId());
        bill.setCustomer(customer);

        bill.getProductItems().forEach(pi -> {
            Product product = productItemRestClient.getProductById(pi.getProductId());
            pi.setProduct(product);
        });

        return bill;
    }

    @GetMapping("/bills/byCustomerId/{customerId}")
    public Collection<Bill> getBillsByCustomerId(@PathVariable Long customerId) {
        Collection<Bill> bills = billRepository.findByCustomerId(customerId);
        Customer customer = customerRestClient.getCustomerById(customerId);

        bills.forEach(bill -> {
            bill.setCustomer(customer);
            bill.getProductItems().forEach(pi -> {
                Product product = productItemRestClient.getProductById(pi.getProductId());
                pi.setProduct(product);
            });
        });

        return bills;
    }
}
