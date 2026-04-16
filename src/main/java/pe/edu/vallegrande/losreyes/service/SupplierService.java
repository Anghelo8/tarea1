package pe.edu.vallegrande.losreyes.service;

import pe.edu.vallegrande.losreyes.model.Supplier;
import pe.edu.vallegrande.losreyes.repository.SupplierRepository;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class SupplierService {

    private final SupplierRepository repo;

    public SupplierService(SupplierRepository repo) {
        this.repo = repo;
    }

    public Mono<Supplier> create(Supplier s) {
        return repo.save(s);
    }

    public Flux<Supplier> findAll() {
        return repo.findAll();
    }

    public Mono<Supplier> findById(String id) {
        return repo.findById(id);
    }

    public Mono<Supplier> update(String id, Supplier s) {
        s.setId(id);
        return repo.save(s);
    }

    public Mono<Void> delete(String id) {
        return repo.deleteById(id);
    }
}