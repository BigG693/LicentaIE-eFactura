package ro.techparts.efactura.controller;

import jakarta.xml.bind.JAXBException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import ro.techparts.efactura.model.Factura;
import ro.techparts.efactura.model.LinieFactura;
import ro.techparts.efactura.model.Produs;
import ro.techparts.efactura.repository.ClientRepository;
import ro.techparts.efactura.repository.FacturaRepository;
import ro.techparts.efactura.repository.ProdusRepository;
import ro.techparts.efactura.service.FacturaService;
import ro.techparts.efactura.service.GenerareXmlService;
import ro.techparts.efactura.service.ValidareXmlService;

import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("/facturi")
public class FacturaController {

    @Autowired
    private FacturaService facturaService;

    @Autowired
    private FacturaRepository facturaRepository;

    @Autowired
    private ClientRepository clientRepository;

    @Autowired
    private ProdusRepository produsRepository;

    @Autowired
    private GenerareXmlService generareXmlService;

    @Autowired
    private ValidareXmlService validareXmlService;

    @GetMapping
    public String lista(Model model) {
        model.addAttribute("facturi", facturaRepository.findAll());
        return "facturi/lista";
    }

    @GetMapping("/nou")
    public String formularNou(Model model) {
        model.addAttribute("factura", new Factura());
        model.addAttribute("clienti", clientRepository.findAll());
        model.addAttribute("produse", produsRepository.findAll());
        return "facturi/formular";
    }

    @PostMapping("/salveaza")
    public String salveaza(@RequestParam Long clientId,
                           @RequestParam String serie,
                           @RequestParam String numar,
                           @RequestParam List<Long> produsId,
                           @RequestParam List<Integer> cantitate) throws JAXBException {

        Factura factura = new Factura();
        factura.setSerie(serie);
        factura.setNumar(numar);
        factura.setDataEmitere(LocalDate.now());
        factura.setClient(clientRepository.findById(clientId).orElseThrow());

        for (int i = 0; i < produsId.size(); i++) {
            Produs produs = produsRepository.findById(produsId.get(i)).orElseThrow();

            LinieFactura linie = new LinieFactura();
            linie.setProdus(produs);
            linie.setCantitate(cantitate.get(i));
            linie.setPretUnitar(produs.getPretUnitar());
            linie.setCotaTva(produs.getCotaTva());
            linie.setFactura(factura);

            factura.getLinii().add(linie);
        }

        // calculul valorilor
        facturaService.calculeazaValori(factura);

        // generarea XML-ului
        String xml = generareXmlService.genereazaXml(factura);
        factura.setXml(xml);

        // validarea XML-ului
        List<String> erori = validareXmlService.valideaza(xml);
        if (erori.isEmpty()) {
            factura.setStareValidare("Valida");
        } else {
            factura.setStareValidare("Invalida: " + String.join("; ", erori));
        }

        // salvarea facturii
        facturaService.salveaza(factura);

        return "redirect:/facturi";
    }

    // descarcarea fisierului XML
    @GetMapping("/{id}/xml")
    public ResponseEntity<byte[]> descarcaXml(@PathVariable Long id) {
        Factura factura = facturaRepository.findById(id).orElseThrow();
        byte[] continut = factura.getXml().getBytes();

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_XML);
        headers.setContentDispositionFormData("attachment",
                "factura_" + factura.getSerie() + factura.getNumar() + ".xml");

        return new ResponseEntity<>(continut, headers, org.springframework.http.HttpStatus.OK);
    }
}