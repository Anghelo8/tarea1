package pe.edu.vallegrande.losreyes.rest;

import pe.edu.vallegrande.losreyes.model.Customer;
import pe.edu.vallegrande.losreyes.service.CustomerService;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/customers")
public class CustomerRest {

    private final CustomerService service;

    public CustomerRest(CustomerService service) {
        this.service = service;
    }

    @PostMapping
    public Mono<Customer> create(@RequestBody Customer c) {
        return service.create(c);
    }

    @GetMapping
    public Flux<Customer> getAll() {
        return service.findAll();
    }

    @GetMapping("/active")
    public Flux<Customer> getActive() {
        return service.findAllActive();
    }

    @GetMapping("/{id}")
    public Mono<Customer> getById(@PathVariable String id) {
        return service.findById(id);
    }

    @PutMapping("/{id}")
    public Mono<Customer> update(@PathVariable String id, @RequestBody Customer c) {
        return service.update(id, c);
    }

    // 🔥 ELIMINACIÓN LÓGICA
    @PutMapping("/delete/{id}")
    public Mono<Customer> delete(@PathVariable String id) {
        return service.deleteLogical(id);
    }

    // 🔥 RESTAURAR
    @PutMapping("/restore/{id}")
    public Mono<Customer> restore(@PathVariable String id) {
        return service.restore(id);
    }
}