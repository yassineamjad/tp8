package edu.mlia.bank;

import java.math.BigDecimal;
import java.util.NoSuchElementException;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly=true)
class Catalogue {
    record Input(String name,String description,BigDecimal price,Long categoryId) {}
    record Item(long id,String name,String description,BigDecimal price,Long categoryId) {}
    record Group(long id,String name,String description) {}

    private final CategoryRepo categories;
    private final CatalogueRepo items;

    Catalogue(CategoryRepo categories,CatalogueRepo items){this.categories=categories;this.items=items;}

    Page<Item> items(Long category,int page,int size) {
        var pageable=PageRequest.of(page,Math.min(size,200));
        return (category==null ? items.findAll(pageable) : items.findByCategoryId(category,pageable)).map(this::view);
    }

    Page<Group> groups(int page,int size) {
        return categories.findAll(PageRequest.of(page,Math.min(size,200))).map(this::view);
    }

    Item get(long id) {return view(items.findById(id).orElseThrow(NoSuchElementException::new));}

    @Transactional
    Item save(Long id,Input input) {
        var category=categories.findById(input.categoryId()).orElseThrow(NoSuchElementException::new);
        var item=id==null ? new CatalogueItem(input.name(),input.description(),input.price(),category)
                : items.findById(id).orElseThrow(NoSuchElementException::new);
        item.name=input.name();item.description=input.description();item.price=input.price();item.category=category;
        return view(items.save(item));
    }

    @Transactional
    Group saveGroup(Long id,Input input) {
        var group=id==null ? new Category(input.name(),input.description())
                : categories.findById(id).orElseThrow(NoSuchElementException::new);
        group.name=input.name();group.description=input.description();
        return view(categories.save(group));
    }

    @Transactional
    void delete(long id) {items.deleteById(id);}

    private Item view(CatalogueItem row){return new Item(row.id,row.name,row.description,row.price,row.category.getId());}
    private Group view(Category row){return new Group(row.id,row.name,row.description);}

    @Bean
    CommandLineRunner fixtureCatalogue(){
        return args->{
            if(categories.count()>0)return;
            for(int c=1;c<=12;c++){
                var group=categories.save(new Category("Catégorie "+c,"Catégorie pour le benchmark"));
                var rows=new java.util.ArrayList<CatalogueItem>();
                for(int i=1;i<=120;i++)rows.add(new CatalogueItem("Article "+c+"-"+i,"Description d’article",new BigDecimal("19.99"),group));
                items.saveAll(rows);
            }
        };
    }
}
