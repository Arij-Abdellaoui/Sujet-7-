package esprit.arijmobilite.entity;

import jakarta.persistence.*;

@Entity
public class Candidature {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private StatutCandidature statut;
    private Double score;

    @ManyToOne
    private Etudiant etudiant;

    @ManyToOne
    private Offre offre;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public StatutCandidature getStatut() {
        return statut;
    }

    public void setStatut(StatutCandidature statut) {
        this.statut = statut;
    }

    public Double getScore() { return score; }
    public void setScore(Double score) { this.score = score; }

    public Etudiant getEtudiant() { return etudiant; }
    public void setEtudiant(Etudiant etudiant) { this.etudiant = etudiant; }

    public Offre getOffre() { return offre; }
    public void setOffre(Offre offre) { this.offre = offre; }
}
