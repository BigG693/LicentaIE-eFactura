package ro.techparts.efactura.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import ro.techparts.efactura.model.Client;
import ro.techparts.efactura.repository.ClientRepository;

@Controller
@RequestMapping("/clienti")
public class ClientController {

    @Autowired
    private ClientRepository clientRepository;

    @GetMapping
    public String lista(Model model) {
        model.addAttribute("clienti", clientRepository.findAll());
        return "clienti/lista";
    }

    @GetMapping("/nou")
    public String formularNou(Model model) {
        model.addAttribute("client", new Client());
        return "clienti/formular";
    }

    @GetMapping("/editare/{id}")
    public String formularEditare(@PathVariable Long id, Model model) {
        Client client = clientRepository.findById(id).orElseThrow();
        model.addAttribute("client", client);
        return "clienti/formular";
    }

    @PostMapping("/salveaza")
    public String salveaza(@ModelAttribute Client client) {
        clientRepository.save(client);
        return "redirect:/clienti";
    }

    @GetMapping("/stergere/{id}")
    public String stergere(@PathVariable Long id) {
        clientRepository.deleteById(id);
        return "redirect:/clienti";
    }
}