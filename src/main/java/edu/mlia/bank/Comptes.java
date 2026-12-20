package edu.mlia.bank;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class Comptes {
    private final CompteRepository repository;

    Comptes(CompteRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<CompteDocument> all() {
        return repository.findAll().stream().map(CompteDocument::from).toList();
    }

    @Transactional(readOnly = true)
    public Optional<CompteDocument> find(long id) {
        return repository.findById(id).map(CompteDocument::from);
    }

    @Transactional
    public CompteDocument create(CompteDocument request) {
        LocalDate date = request.validDate();
        return CompteDocument.from(repository.save(new Compte(request.solde, date, request.type, null)));
    }

    @Transactional
    public Optional<CompteDocument> replace(long id, CompteDocument request) {
        LocalDate date = request.validDate();
        return repository.findById(id).map(compte -> {
            compte.replace(request.solde, date, request.type);
            return CompteDocument.from(compte);
        });
    }

    @Transactional
    public boolean delete(long id) {
        return repository.findById(id).map(compte -> {
            repository.delete(compte);
            return true;
        }).orElse(false);
    }
}
