package pe.edu.vallegrande.losreyes.repository;

import pe.edu.vallegrande.losreyes.model.Supplier;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;

public interface SupplierRepository extends ReactiveMongoRepository<Supplier, String> {
}