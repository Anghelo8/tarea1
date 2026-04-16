package pe.edu.vallegrande.losreyes.repository;

import pe.edu.vallegrande.losreyes.model.Customer;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;

public interface CustomerRepository extends ReactiveMongoRepository<Customer, String> {
}