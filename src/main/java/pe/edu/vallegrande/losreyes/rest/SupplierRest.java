package pe.edu.vallegrande.losreyes.rest;

import pe.edu.vallegrande.losreyes.model.Supplier;
import pe.edu.vallegrande.losreyes.service.SupplierService;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/suppliers")
public class SupplierRest {

    private final SupplierService service;

    public SupplierRest(SupplierService service) {
        this.service = service;
    }

    @PostMapping
    public Mono<Supplier> create(@RequestBody Supplier s) {
        return service.create(s);
    }

    @GetMapping
    public Flux<Supplier> getAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Mono<Supplier> getById(@PathVariable String id) {
        return service.findById(id);
    }

    @PutMapping("/{id}")
    public Mono<Supplier> update(@PathVariable String id, @RequestBody Supplier s) {
        return service.update(id, s);
    }

    @DeleteMapping("/{id}")
    public Mono<Void> delete(@PathVariable String id) {
        return service.delete(id);
    }
}