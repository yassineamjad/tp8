package edu.mlia.bank;

import java.net.URI;
import java.time.DateTimeException;
import java.util.List;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = {"/api/comptes", "/banque/comptes"},
        produces = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE})
public class MvcComptes {
    private final Comptes comptes;

    MvcComptes(Comptes comptes) {
        this.comptes = comptes;
    }

    @GetMapping
    public List<CompteDocument> all() { return comptes.all(); }

    @GetMapping("/{id}")
    public ResponseEntity<CompteDocument> find(@PathVariable long id) {
        return ResponseEntity.of(comptes.find(id));
    }

    @PostMapping(consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE})
    public ResponseEntity<CompteDocument> create(@RequestBody CompteDocument request) {
        CompteDocument created = comptes.create(request);
        return ResponseEntity.created(URI.create("/api/comptes/" + created.id)).body(created);
    }

    @PutMapping(value = "/{id}", consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE})
    public ResponseEntity<CompteDocument> replace(@PathVariable long id, @RequestBody CompteDocument request) {
        return ResponseEntity.of(comptes.replace(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable long id) {
        return comptes.delete(id) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }

    @ExceptionHandler({IllegalArgumentException.class, DateTimeException.class})
    ResponseEntity<Void> invalidInput() {
        return ResponseEntity.badRequest().build();
    }
}
