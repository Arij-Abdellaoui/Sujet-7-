package esprit.arijmobilite.service;

import esprit.arijmobilite.entity.Favourite;
import esprit.arijmobilite.entity.Etudiant;
import esprit.arijmobilite.entity.Offre;
import esprit.arijmobilite.repository.FavouriteRepository;
import esprit.arijmobilite.repository.EtudiantRepository;
import esprit.arijmobilite.repository.OffreRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FavouriteService {

    private final FavouriteRepository favouriteRepository;
    private final EtudiantRepository etudiantRepository;
    private final OffreRepository offreRepository;

    public FavouriteService(FavouriteRepository favouriteRepository,
                            EtudiantRepository etudiantRepository,
                            OffreRepository offreRepository) {
        this.favouriteRepository = favouriteRepository;
        this.etudiantRepository = etudiantRepository;
        this.offreRepository = offreRepository;
    }

    public List<Favourite> getFavouritesByStudent(Long studentId) {
        return favouriteRepository.findByEtudiantId(studentId);
    }

    public Favourite addFavourite(Long studentId, Long offerId) {
        if (favouriteRepository.existsByEtudiantIdAndOffreId(studentId, offerId)) {
            throw new IllegalStateException("Offer already in favourites");
        }

        Etudiant student = etudiantRepository.findById(studentId)
                .orElseThrow(() -> new IllegalArgumentException("Student not found"));
        Offre offer = offreRepository.findById(offerId)
                .orElseThrow(() -> new IllegalArgumentException("Offer not found"));

        Favourite favourite = new Favourite(student, offer);
        return favouriteRepository.save(favourite);
    }

    public void removeFavourite(Long favouriteId) {
        if (!favouriteRepository.existsById(favouriteId)) {
            throw new IllegalArgumentException("Favourite not found");
        }
        favouriteRepository.deleteById(favouriteId);
    }

    // New method to check if a favorite exists
    public boolean existsFavourite(Long studentId, Long offerId) {
        return favouriteRepository.existsByEtudiantIdAndOffreId(studentId, offerId);
    }
}