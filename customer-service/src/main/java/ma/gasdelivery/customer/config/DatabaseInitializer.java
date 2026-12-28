package ma.gasdelivery.customer.config;

import lombok.RequiredArgsConstructor;
import ma.gasdelivery.customer.entity.Customer;
import ma.gasdelivery.customer.repository.CustomerRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class DatabaseInitializer implements CommandLineRunner {

    private final CustomerRepository customerRepository;

    @Override
    public void run(String... args) {
        if (customerRepository.count() > 0) {
            return;
        }

        customerRepository.saveAll(List.of(
                Customer.builder().firstName("Ahmed").lastName("Benali").email("ahmed.benali@example.com").build(),
                Customer.builder().firstName("Fatima").lastName("Zahra").email("fatima.zahra@example.com").build(),
                Customer.builder().firstName("Youssef").lastName("El Amrani").email("youssef.elamrani@example.com").build(),
                Customer.builder().firstName("Salma").lastName("Idrissi").email("salma.idrissi@example.com").build(),
                Customer.builder().firstName("Karim").lastName("Tazi").email("karim.tazi@example.com").build()
        ));
    }
}