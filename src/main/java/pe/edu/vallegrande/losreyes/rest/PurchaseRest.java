package pe.edu.vallegrande.losreyes.rest;

import pe.edu.vallegrande.losreyes.model.Purchase;
import pe.edu.vallegrande.losreyes.service.PurchaseService;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/purchases")
public class PurchaseRest {

    private final PurchaseService service;

    public PurchaseRest(PurchaseService service) {
        this.service = service;
    }

    @PostMapping
    public Mono<Purchase> create(@RequestBody Purchase p) {
        return service.create(p);
    }

    @GetMapping
    public Flux<Purchase> getAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Mono<Purchase> getById(@PathVariable String id) {
        return service.findById(id);
    }

    @PutMapping("/{id}")
    public Mono<Purchase> update(@PathVariable String id, @RequestBody Purchase p) {
        return service.update(id, p);
    }

    @DeleteMapping("/{id}")
    public Mono<Void> delete(@PathVariable String id) {
        return service.delete(id);
    }
}