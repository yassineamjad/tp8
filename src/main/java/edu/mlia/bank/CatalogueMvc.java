package edu.mlia.bank;

import java.util.NoSuchElementException;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/mvc-catalogue")
class CatalogueMvc {
    private final Catalogue model;
    CatalogueMvc(Catalogue model){this.model=model;}

    @GetMapping("/items") Object items(@RequestParam(required=false) Long categoryId,@RequestParam(defaultValue="0") int page,@RequestParam(defaultValue="50") int size){return model.items(categoryId,page,size);}
    @GetMapping("/items/{id}") Object item(@PathVariable long id){return model.get(id);}
    @GetMapping("/categories/{id}/items") Object categoryItems(@PathVariable long id,@RequestParam(defaultValue="0") int page,@RequestParam(defaultValue="50") int size){return model.items(id,page,size);}
    @GetMapping("/categories") Object categories(@RequestParam(defaultValue="0") int page,@RequestParam(defaultValue="50") int size){return model.groups(page,size);}
    @PostMapping("/items") @ResponseStatus(HttpStatus.CREATED) Object create(@RequestBody Catalogue.Input input){return model.save(null,input);}
    @PutMapping("/items/{id}") Object update(@PathVariable long id,@RequestBody Catalogue.Input input){return model.save(id,input);}
    @DeleteMapping("/items/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) void delete(@PathVariable long id){model.delete(id);}
    @PostMapping("/categories") @ResponseStatus(HttpStatus.CREATED) Object createCategory(@RequestBody Catalogue.Input input){return model.saveGroup(null,input);}
    @PutMapping("/categories/{id}") Object updateCategory(@PathVariable long id,@RequestBody Catalogue.Input input){return model.saveGroup(id,input);}

    @ExceptionHandler(NoSuchElementException.class)
    ResponseEntity<Void> missing(){return ResponseEntity.notFound().build();}
}
