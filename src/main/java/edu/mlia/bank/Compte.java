package edu.mlia.bank;

import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
public class Compte {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull @DecimalMin("0.00") @Column(nullable = false, precision = 14, scale = 2)
    private BigDecimal solde;

    @NotNull @Column(nullable = false)
    private LocalDate dateCreation;

    @NotNull @Enumerated(EnumType.STRING) @Column(nullable = false)
    private TypeCompte type;

    @ManyToOne(fetch = FetchType.LAZY)
    private Client client;

    protected Compte() {}

    Compte(BigDecimal solde, LocalDate dateCreation, TypeCompte type, Client client) {
        this.client = client;
        replace(solde, dateCreation, type);
    }

    void replace(BigDecimal solde, LocalDate dateCreation, TypeCompte type) {
        this.solde = solde;
        this.dateCreation = dateCreation;
        this.type = type;
    }

    public Long getId() { return id; }
    public BigDecimal getSolde() { return solde; }
    public LocalDate getDateCreation() { return dateCreation; }
    public TypeCompte getType() { return type; }
    public Client getClient() { return client; }
}
