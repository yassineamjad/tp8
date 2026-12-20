package edu.mlia.bank;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.*;

@RepositoryRestResource(collectionResourceRel="items",path="items")
public interface CatalogueRepo extends JpaRepository<CatalogueItem,Long> {
    @RestResource(path="byCategoryId",rel="byCategoryId")
    Page<CatalogueItem> findByCategoryId(@Param("categoryId") long category, Pageable pageable);
}
