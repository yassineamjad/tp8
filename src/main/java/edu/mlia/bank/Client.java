package edu.mlia.bank;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Client {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank @Column(nullable = false)
    private String nom;

    @NotBlank @Email @Column(nullable = false, unique = true)
    private String email;

    @OneToMany(mappedBy = "client")
    private List<Compte> comptes = new ArrayList<>();

    protected Client() {}

    Client(String nom, String email) {
        this.nom = nom;
        this.email = email;
    }

    public Long getId() { return id; }
    public String getNom() { return nom; }
    public String getEmail() { return email; }
    public List<Compte> getComptes() { return comptes; }
}
