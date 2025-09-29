package esprit.arijmobilite.repository;

import esprit.arijmobilite.entity.*;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EtudiantRepository extends JpaRepository<Etudiant, Long> {
    Etudiant findByIdentifiant(String identifiant);
}

