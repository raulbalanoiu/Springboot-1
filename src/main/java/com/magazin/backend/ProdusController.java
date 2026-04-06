package com.magazin.backend;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/produse") 
public class ProdusController {

    @Autowired
    private ProdusRepository produsRepository;

    @GetMapping
    public List<Produs> getToateProdusele() {
        return produsRepository.findAll();
    }

    @PostMapping
    public Produs adaugaProdus(@RequestBody Produs produsNou) {
        return produsRepository.save(produsNou);
    }
}