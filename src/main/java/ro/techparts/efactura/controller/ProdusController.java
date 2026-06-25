package ro.techparts.efactura.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import ro.techparts.efactura.model.Produs;
import ro.techparts.efactura.repository.ProdusRepository;

@Controller
@RequestMapping("/produse")
public class ProdusController {

    @Autowired
    private ProdusRepository produsRepository;

    @GetMapping
    public String lista(Model model) {
        model.addAttribute("produse", produsRepository.findAll());
        return "produse/lista";
    }

    @GetMapping("/nou")
    public String formularNou(Model model) {
        model.addAttribute("produs", new Produs());
        return "produse/formular";
    }

    @GetMapping("/editare/{id}")
    public String formularEditare(@PathVariable Long id, Model model) {
        Produs produs = produsRepository.findById(id).orElseThrow();
        model.addAttribute("produs", produs);
        return "produse/formular";
    }

    @PostMapping("/salveaza")
    public String salveaza(@ModelAttribute Produs produs) {
        produsRepository.save(produs);
        return "redirect:/produse";
    }

    @GetMapping("/stergere/{id}")
    public String stergere(@PathVariable Long id) {
        produsRepository.deleteById(id);
        return "redirect:/produse";
    }
}