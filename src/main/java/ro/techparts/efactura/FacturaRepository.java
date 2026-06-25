package ro.techparts.efactura.repository;

import ro.techparts.efactura.model.Factura;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface FacturaRepository extends JpaRepository<Factura, Long> {
    List<Factura> findByClientId(Long clientId);
}