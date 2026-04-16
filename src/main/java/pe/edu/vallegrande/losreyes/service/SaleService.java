package pe.edu.vallegrande.losreyes.service;

import pe.edu.vallegrande.losreyes.model.Sale;
import pe.edu.vallegrande.losreyes.repository.SaleRepository;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class SaleService {

    private final SaleRepository repo;

    public SaleService(SaleRepository repo) {
        this.repo = repo;
    }

    public Mono<Sale> create(Sale s) {
        return repo.save(s);
    }

    public Flux<Sale> findAll() {
        return repo.findAll();
    }

    public Mono<Sale> findById(String id) {
        return repo.findById(id);
    }

    public Mono<Sale> update(String id, Sale s) {
        s.setId(id);
        return repo.save(s);
    }

    public Mono<Void> delete(String id) {
        return repo.deleteById(id);
    }
}