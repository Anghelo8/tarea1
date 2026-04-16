package pe.edu.vallegrande.losreyes.service;

import pe.edu.vallegrande.losreyes.model.Product;
import pe.edu.vallegrande.losreyes.repository.ProductRepository;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class ProductService {

    private final ProductRepository repo;

    public ProductService(ProductRepository repo) {
        this.repo = repo;
    }

    public Mono<Product> create(Product p) {
        return repo.save(p);
    }

    public Flux<Product> findAll() {
        return repo.findAll();
    }

    public Mono<Product> findById(String id) {
        return repo.findById(id);
    }

    public Mono<Product> update(String id, Product p) {
        p.setId(id);
        return repo.save(p);
    }

    public Mono<Void> delete(String id) {
        return repo.deleteById(id);
    }
}