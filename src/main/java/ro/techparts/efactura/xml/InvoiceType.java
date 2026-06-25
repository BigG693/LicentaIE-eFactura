package ro.techparts.efactura.xml;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@XmlRootElement(name = "Invoice")
@XmlAccessorType(XmlAccessType.FIELD)
public class InvoiceType {

    @XmlElement(name = "CustomizationID")
    private String customizationID;

    @XmlElement(name = "ID")
    private String id;

    @XmlElement(name = "IssueDate")
    private String issueDate;

    @XmlElement(name = "AccountingSupplierParty")
    private PartyType furnizor;

    @XmlElement(name = "AccountingCustomerParty")
    private PartyType client;

    @XmlElement(name = "InvoiceLine")
    private List<InvoiceLineType> linii = new ArrayList<>();

    @XmlElement(name = "TaxExclusiveAmount")
    private BigDecimal valoareFaraTva;

    @XmlElement(name = "TaxAmount")
    private BigDecimal valoareTva;

    @XmlElement(name = "PayableAmount")
    private BigDecimal total;

    public String getCustomizationID() {
        return customizationID;
    }

    public void setCustomizationID(String customizationID) {
        this.customizationID = customizationID;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getIssueDate() {
        return issueDate;
    }

    public void setIssueDate(String issueDate) {
        this.issueDate = issueDate;
    }

    public PartyType getFurnizor() {
        return furnizor;
    }

    public void setFurnizor(PartyType furnizor) {
        this.furnizor = furnizor;
    }

    public PartyType getClient() {
        return client;
    }

    public void setClient(PartyType client) {
        this.client = client;
    }

    public List<InvoiceLineType> getLinii() {
        return linii;
    }

    public void setLinii(List<InvoiceLineType> linii) {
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
}