package pe.edu.vallegrande.losreyes.repository;

import pe.edu.vallegrande.losreyes.model.Product;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;

public interface ProductRepository extends ReactiveMongoRepository<Product, String> {
}