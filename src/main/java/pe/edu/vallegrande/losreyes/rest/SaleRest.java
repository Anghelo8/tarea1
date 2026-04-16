package pe.edu.vallegrande.losreyes.rest;

import pe.edu.vallegrande.losreyes.model.Sale;
import pe.edu.vallegrande.losreyes.service.SaleService;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/sales")
public class SaleRest {

    private final SaleService service;

    public SaleRest(SaleService service) {
        this.service = service;
    }

    @PostMapping
    public Mono<Sale> create(@RequestBody Sale s) {
        return service.create(s);
    }

    @GetMapping
    public Flux<Sale> getAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Mono<Sale> getById(@PathVariable String id) {
        return service.findById(id);
    }

    @PutMapping("/{id}")
    public Mono<Sale> update(@PathVariable String id, @RequestBody Sale s) {
        return service.update(id, s);
    }

    @DeleteMapping("/{id}")
    public Mono<Void> delete(@PathVariable String id) {
        return service.delete(id);
    }
}