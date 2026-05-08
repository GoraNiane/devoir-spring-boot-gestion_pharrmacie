package pharmacie_gestion.projet.controller;

import pharmacie_gestion.projet.services.PharmacieService;
import pharmacie_gestion.projet.test.entity.Pharmacie;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pharmacies")
public class PharmacieController {

    private final PharmacieService pharmacieService;

    public PharmacieController(PharmacieService pharmacieService) {
        this.pharmacieService = pharmacieService;
    }

    @GetMapping
    public List<Pharmacie> getAll() {
        return pharmacieService.getAll();
    }

    @PostMapping
    public Pharmacie save(@RequestBody Pharmacie pharmacie) {
        return pharmacieService.save(pharmacie);
    }
}