package ro.techparts.efactura.repository;

import ro.techparts.efactura.model.LinieFactura;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LinieFacturaRepository extends JpaRepository<LinieFactura, Long> {
}