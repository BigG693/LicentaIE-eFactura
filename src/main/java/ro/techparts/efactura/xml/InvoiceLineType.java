package ro.techparts.efactura.xml;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import java.math.BigDecimal;

@XmlAccessorType(XmlAccessType.FIELD)
public class InvoiceLineType {

    @XmlElement(name = "ID")
    private String id;

    @XmlElement(name = "Item")
    private String denumireProdus;

    @XmlElement(name = "InvoicedQuantity")
    private int cantitate;

    @XmlElement(name = "PriceAmount")
    private BigDecimal pretUnitar;

    @XmlElement(name = "LineExtensionAmount")
    private BigDecimal valoareFaraTva;

    @XmlElement(name = "TaxAmount")
    private BigDecimal valoareTva;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getDenumireProdus() {
        return denumireProdus;
    }

    public void setDenumireProdus(String denumireProdus) {
        this.denumireProdus = denumireProdus;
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