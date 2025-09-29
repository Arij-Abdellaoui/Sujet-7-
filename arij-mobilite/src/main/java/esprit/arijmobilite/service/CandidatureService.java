package esprit.arijmobilite.service;

import esprit.arijmobilite.entity.Candidature;
import esprit.arijmobilite.entity.StatutCandidature;
import esprit.arijmobilite.repository.CandidatureRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CandidatureService {
    @Autowired
    private CandidatureRepository candidatureRepository;

    @Autowired
    private EmailService emailService;

    public List<Candidature> findAll() {
        return candidatureRepository.findAll();
    }

    public Candidature save(Candidature candidature) {
        Candidature savedCandidature = candidatureRepository.save(candidature);

        // Send email notification if status is ACCEPTED
        if (savedCandidature.getStatut() == StatutCandidature.ACCEPTED) {
            String recipientEmail = savedCandidature.getEtudiant().getEmail();
            String subject = "Congratulations! Your Application Has Been Accepted";
            String message = String.format(
                    "Dear %s %s,\n\n" +
                            "We are pleased to inform you that your application for the offer at '%s' has been accepted!\n" +
                            "Please contact us for the next steps.\n\n" +
                            "Best regards,\n" +
                            "The ARIJ Mobilite Team",
                    savedCandidature.getEtudiant().getPrenom(),
                    savedCandidature.getEtudiant().getNom(),
                    savedCandidature.getOffre().getUniversite()
            );

            emailService.sendEmail(recipientEmail, subject, message);
        }

        return savedCandidature;
    }

    public Candidature findById(Long id) {
        return candidatureRepository.findById(id).orElse(null);
    }

    public void delete(Long id) {
        candidatureRepository.deleteById(id);
    }
}