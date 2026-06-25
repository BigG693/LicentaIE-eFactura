package ro.techparts.efactura.repository;

import ro.techparts.efactura.model.Client;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientRepository extends JpaRepository<Client, Long> {
}