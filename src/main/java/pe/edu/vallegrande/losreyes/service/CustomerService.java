package pe.edu.vallegrande.losreyes.service;

import pe.edu.vallegrande.losreyes.model.Customer;
import pe.edu.vallegrande.losreyes.repository.CustomerRepository;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class CustomerService {

    private final CustomerRepository repo;

    public CustomerService(CustomerRepository repo) {
        this.repo = repo;
    }

    public Mono<Customer> create(Customer c) {
        return repo.save(c);
    }

    public Flux<Customer> findAll() {
        return repo.findAll();
    }

    public Mono<Customer> findById(String id) {
        return repo.findById(id);
    }

    public Mono<Customer> update(String id, Customer c) {
        c.setId(id);
        return repo.save(c);
    }

    // 🔥 ELIMINACIÓN LÓGICA (DESACTIVAR)
    public Mono<Customer> deleteLogical(String id) {
        return repo.findById(id)
                .flatMap(c -> {
                    c.setStatus(false);
                    return repo.save(c);
                });
    }

    // 🔥 RESTAURAR
    public Mono<Customer> restore(String id) {
        return repo.findById(id)
                .flatMap(c -> {
                    c.setStatus(true);
                    return repo.save(c);
                });
    }

    // 🔥 SOLO ACTIVOS
    public Flux<Customer> findAllActive() {
        return repo.findAll()
                .filter(Customer::isStatus);
    }
}