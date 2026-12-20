package edu.mlia.bank;

import java.math.BigDecimal;
import java.time.LocalDate;
import org.glassfish.jersey.server.ResourceConfig;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.data.rest.webmvc.config.RepositoryRestConfigurer;

@SpringBootApplication
public class Bank {
    public static void main(String[] args) {
        SpringApplication.run(Bank.class, args);
    }

    @Bean
    ResourceConfig jersey() {
        return new JerseyConfig();
    }

    @Bean
    CommandLineRunner fixtures(CompteRepository comptes, ClientRepository clients) {
        return args -> {
            Client client = clients.save(new Client("Salma", "salma@example.test"));
            comptes.save(new Compte(new BigDecimal("500.00"), LocalDate.now(), TypeCompte.COURANT, client));
            comptes.save(new Compte(new BigDecimal("1200.00"), LocalDate.now(), TypeCompte.EPARGNE, client));
        };
    }

    @Bean
    RepositoryRestConfigurer exposeIds() {
        return RepositoryRestConfigurer.withConfig(config -> config.exposeIdsFor(Compte.class, Client.class, Category.class, CatalogueItem.class));
    }
}
