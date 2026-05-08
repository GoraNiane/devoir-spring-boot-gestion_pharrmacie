package pharmacie_gestion.projet.services;

import pharmacie_gestion.projet.Repository.PharmacieRepository;

import pharmacie_gestion.projet.test.entity.Pharmacie;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PharmacieService {

    private final PharmacieRepository pharmacieRepository;

    public PharmacieService(PharmacieRepository pharmacieRepository) {
        this.pharmacieRepository = pharmacieRepository;
    }

    public List<Pharmacie> getAll() {
        return pharmacieRepository.findAll();
    }

    public Pharmacie save(Pharmacie pharmacie) {
        return pharmacieRepository.save(pharmacie);
    }
}