package pharmacie_gestion.projet.Repository;

import pharmacie_gestion.projet.test.entity.Pharmacie;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PharmacieRepository extends JpaRepository<Pharmacie, Long> {
}
