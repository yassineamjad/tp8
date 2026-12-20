package edu.mlia.bank;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.data.rest.core.annotation.RestResource;

@RepositoryRestResource(collectionResourceRel = "comptes", path = "comptes")
public interface CompteRepository extends JpaRepository<Compte, Long> {
    @RestResource(path = "byType", rel = "byType")
    Page<Compte> findByType(@Param("type") TypeCompte type, Pageable pageable);
}
