package pe.edu.vallegrande.losreyes.service;

import pe.edu.vallegrande.losreyes.model.Purchase;
import pe.edu.vallegrande.losreyes.repository.PurchaseRepository;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class PurchaseService {

    private final PurchaseRepository repo;

    public PurchaseService(PurchaseRepository repo) {
        this.repo = repo;
    }

    public Mono<Purchase> create(Purchase p) {
        return repo.save(p);
    }

    public Flux<Purchase> findAll() {
        return repo.findAll();
    }

    public Mono<Purchase> findById(String id) {
        return repo.findById(id);
    }

    public Mono<Purchase> update(String id, Purchase p) {
        p.setId(id);
        return repo.save(p);
    }

    public Mono<Void> delete(String id) {
        return repo.deleteById(id);
    }
}