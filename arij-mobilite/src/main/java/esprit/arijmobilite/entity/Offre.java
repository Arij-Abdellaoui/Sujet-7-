package esprit.arijmobilite.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class Offre {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String universite;
    private String pays;
    private String niveau;
    private String langue;
    private String description;
    private String image;
    private Integer nbrstudents;
    private LocalDate endofoffer;

    @ManyToOne
    private Admin admin;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getUniversite() { return universite; }
    public void setUniversite(String universite) { this.universite = universite; }

    public String getPays() { return pays; }
    public void setPays(String pays) { this.pays = pays; }

    public String getNiveau() { return niveau; }
    public void setNiveau(String niveau) { this.niveau = niveau; }

    public String getLangue() { return langue; }
    public void setLangue(String langue) { this.langue = langue; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getImage() { return image; }
    public void setImage(String image) { this.image = image; }

    public Integer getNbrstudents() { return nbrstudents; }
    public void setNbrstudents(Integer nbrstudents) { this.nbrstudents = nbrstudents; }

    public LocalDate getEndofoffer() { return endofoffer; }
    public void setEndofoffer(LocalDate endofoffer) { this.endofoffer = endofoffer; }

    public Admin getAdmin() { return admin; }
    public void setAdmin(Admin admin) { this.admin = admin; }
}