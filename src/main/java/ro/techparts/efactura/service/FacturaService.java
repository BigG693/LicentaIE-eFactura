package ro.techparts.efactura.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ro.techparts.efactura.model.Factura;
import ro.techparts.efactura.model.LinieFactura;
import ro.techparts.efactura.repository.FacturaRepository;

import java.math.BigDecimal;

@Service
public class FacturaService {

    @Autowired
    private FacturaRepository facturaRepository;

    public void calculeazaValori(Factura factura) {
        BigDecimal totalFaraTva = BigDecimal.ZERO;
        BigDecimal totalTva = BigDecimal.ZERO;

        for (LinieFactura linie : factura.getLinii()) {
            BigDecimal valoareLinie = linie.getPretUnitar()
                    .multiply(BigDecimal.valueOf(linie.getCantitate()));
            BigDecimal tvaLinie = valoareLinie
                    .multiply(linie.getCotaTva())
                    .divide(BigDecimal.valueOf(100));

            linie.setValoareFaraTva(valoareLinie);
            linie.setValoareTva(tvaLinie);

            totalFaraTva = totalFaraTva.add(valoareLinie);
            totalTva = totalTva.add(tvaLinie);
        }

        factura.setValoareFaraTva(totalFaraTva);
        factura.setValoareTva(totalTva);
        factura.setTotal(totalFaraTva.add(totalTva));
    }

    public Factura salveaza(Factura factura) {
        return facturaRepository.save(factura);
    }
}