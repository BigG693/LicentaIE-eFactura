package ro.techparts.efactura.repository;

import ro.techparts.efactura.model.Produs;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdusRepository extends JpaRepository<Produs, Long> {
}