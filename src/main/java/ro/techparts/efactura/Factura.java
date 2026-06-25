package ro.techparts.efactura.model;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "factura")
public class Factura {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String serie;
    private String numar;
    private LocalDate dataEmitere;

    @ManyToOne
    @JoinColumn(name = "client_id")
    private Client client;

    @OneToMany(mappedBy = "factura", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<LinieFactura> linii = new ArrayList<>();

    private BigDecimal valoareFaraTva;
    private BigDecimal valoareTva;
    private BigDecimal total;

    @Lob
    @Column(columnDefinition = "TEXT")
    private String xml;

    private String stareValidare;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSerie() {
        return serie;
    }

    public void setSerie(String serie) {
        this.serie = serie;
    }

    public String getNumar() {
        return numar;
    }

    public void setNumar(String numar) {
        this.numar = numar;
    }

    public LocalDate getDataEmitere() {
        return dataEmitere;
    }

    public void setDataEmitere(LocalDate dataEmitere) {
        this.dataEmitere = dataEmitere;
    }

    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    }

    public List<LinieFactura> getLinii() {
        return linii;
    }

    public void setLinii(List<LinieFactura> linii) {
        this.linii = linii;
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

    public BigDecimal getTotal() {
        return total;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
    }

    public String getXml() {
        return xml;
    }

    public void setXml(String xml) {
        this.xml = xml;
    }

    public String getStareValidare() {
        return stareValidare;
    }

    public void setStareValidare(String stareValidare) {
        this.stareValidare = stareValidare;
    }
}