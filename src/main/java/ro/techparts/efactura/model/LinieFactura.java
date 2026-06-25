package ro.techparts.efactura.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import java.math.BigDecimal;

@Entity
public class LinieFactura {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Factura factura;

    @ManyToOne
    private Produs produs;

    private int cantitate;
    private BigDecimal pretUnitar;
    private BigDecimal cotaTva;
    private BigDecimal valoareFaraTva;
    private BigDecimal valoareTva;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Factura getFactura() {
        return factura;
    }

    public void setFactura(Factura factura) {
        this.factura = factura;
    }

    public Produs getProdus() {
        return produs;
    }

    public void setProdus(Produs produs) {
        this.produs = produs;
    }

    public int getCantitate() {
        return cantitate;
    }

    public void setCantitate(int cantitate) {
        this.cantitate = cantitate;
    }

    public BigDecimal getPretUnitar() {
        return pretUnitar;
    }

    public void setPretUnitar(BigDecimal pretUnitar) {
        this.pretUnitar = pretUnitar;
    }

    public BigDecimal getCotaTva() {
        return cotaTva;
    }

    public void setCotaTva(BigDecimal cotaTva) {
        this.cotaTva = cotaTva;
    }

    public BigDecimal getValoareFaraTva() {
        return valoareFaraTva;
    }

    public void setValoareFaraTva(BigDecimal valoareFaraTva) {
        this.valoareFaraTva = valoareFaraTva;
    }

    public BigDecimal getValoareTva() {
        return valoareTva;
    }

    public void setValoareTva(BigDecimal valoareTva) {
        this.valoareTva = valoareTva;
    }
}