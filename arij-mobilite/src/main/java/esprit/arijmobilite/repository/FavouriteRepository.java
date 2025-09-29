package esprit.arijmobilite.repository;

import esprit.arijmobilite.entity.Favourite;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FavouriteRepository extends JpaRepository<Favourite, Long> {
    List<Favourite> findByEtudiantId(Long etudiantId);
    boolean existsByEtudiantIdAndOffreId(Long etudiantId, Long offreId);
}
