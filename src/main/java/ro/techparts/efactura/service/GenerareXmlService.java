package ro.techparts.efactura.service;

import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Marshaller;
import org.springframework.stereotype.Service;
import ro.techparts.efactura.model.Factura;
import ro.techparts.efactura.model.LinieFactura;
import ro.techparts.efactura.xml.InvoiceLineType;
import ro.techparts.efactura.xml.InvoiceType;
import ro.techparts.efactura.xml.PartyType;

import java.io.StringWriter;

@Service
public class GenerareXmlService {

    public String genereazaXml(Factura factura) throws JAXBException {
        InvoiceType invoice = construiesteInvoice(factura);

        JAXBContext context = JAXBContext.newInstance(InvoiceType.class);
        Marshaller marshaller = context.createMarshaller();
        marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);

        StringWriter writer = new StringWriter();
        marshaller.marshal(invoice, writer);
        return writer.toString();
    }

    private InvoiceType construiesteInvoice(Factura factura) {
        InvoiceType invoice = new InvoiceType();

        // identificatorul specificatiei nationale RO_CIUS
        invoice.setCustomizationID("urn:cen.eu:en16931:2017#compliant#urn:efactura.mfinante.ro:CIUS-RO:1.0.1");
        invoice.setId(factura.getSerie() + factura.getNumar());
        invoice.setIssueDate(factura.getDataEmitere().toString());

        // datele firmei emitente (TechParts)
        PartyType furnizor = new PartyType();
        furnizor.setDenumire("TechParts S.R.L.");
        furnizor.setCui("RO12345678");
        furnizor.setAdresa("Str. Memorandumului 28");
        furnizor.setOras("Cluj-Napoca");
        furnizor.setJudet("Cluj");
        furnizor.setTara("RO");
        invoice.setFurnizor(furnizor);

        // datele clientului
        PartyType client = new PartyType();
        client.setDenumire(factura.getClient().getDenumire());
        client.setCui(factura.getClient().getCui());
        client.setAdresa(factura.getClient().getAdresa());
        client.setOras(factura.getClient().getOras());
        client.setJudet(factura.getClient().getJudet());
        client.setTara(factura.getClient().getTara());
        invoice.setClient(client);

        // liniile facturii
        int nr = 1;
        for (LinieFactura linie : factura.getLinii()) {
            InvoiceLineType linieXml = new InvoiceLineType();
            linieXml.setId(String.valueOf(nr));
            linieXml.setDenumireProdus(linie.getProdus().getDenumire());
            linieXml.setCantitate(linie.getCantitate());
            linieXml.setPretUnitar(linie.getPretUnitar());
            linieXml.setValoareFaraTva(linie.getValoareFaraTva());
            linieXml.setValoareTva(linie.getValoareTva());
            invoice.getLinii().add(linieXml);
            nr++;
        }

        // totalurile
        invoice.setValoareFaraTva(factura.getValoareFaraTva());
        invoice.setValoareTva(factura.getValoareTva());
        invoice.setTotal(factura.getTotal());

        return invoice;
    }
}