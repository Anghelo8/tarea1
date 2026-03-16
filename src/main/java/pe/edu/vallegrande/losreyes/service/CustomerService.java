package pe.edu.vallegrande.losreyes.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import pe.edu.vallegrande.losreyes.model.Customer;
import pe.edu.vallegrande.losreyes.repository.CustomerRepository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class CustomerService {

    private final CustomerRepository repository;

    public Flux<Customer> findAllActive() {
        return repository.findByStatus(true);
    }

    public Flux<Customer> findAllInactive() {
        return repository.findByStatus(false);
    }

    public Mono<Customer> findById(String id) {
        return repository.findById(id);
    }

    public Mono<Customer> create(Customer customer) {
        customer.setStatus(true);
        // Al crear, inicializamos updatedAt igual que la creación
        customer.setUpdatedAt(LocalDateTime.now()); 
        return repository.save(customer);
    }

    public Mono<Customer> update(String id, Customer customer) {
        return repository.findById(id)
                .flatMap(existing -> {
                    customer.setId(id);
                    customer.setCreatedAt(existing.getCreatedAt()); // Mantener fecha original
                    
                    // 🔹 ÚNICO LUGAR DONDE SE ACTUALIZA EL UPDATE
                    customer.setUpdatedAt(LocalDateTime.now()); 
                    
                    // Mantener fechas de borrado si existían
                    customer.setDeletedAt(existing.getDeletedAt());
                    customer.setRestoredAt(existing.getRestoredAt());
                    
                    return repository.save(customer);
                });
    }

    public Mono<Customer> deleteLogical(String id) {
        return repository.findById(id)
                .flatMap(customer -> {
                    customer.setStatus(false);
                    customer.setDeletedAt(LocalDateTime.now());
                    customer.setRestoredAt(null);
                    // 🚫 No tocamos updatedAt aquí
                    return repository.save(customer);
                });
    }

    public Mono<Customer> restore(String id) {
        return repository.findById(id)
                .flatMap(customer -> {
                    customer.setStatus(true);
                    customer.setRestoredAt(LocalDateTime.now());
                    customer.setDeletedAt(null);
                    // 🚫 No tocamos updatedAt aquí
                    return repository.save(customer);
                });
    }

    public Mono<Void> deletePhysical(String id) {
        return repository.deleteById(id);
    }
}