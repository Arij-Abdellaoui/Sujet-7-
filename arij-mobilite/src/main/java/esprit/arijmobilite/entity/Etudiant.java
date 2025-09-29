    package esprit.arijmobilite.entity;

    import jakarta.persistence.*;

    @Entity
    public class Etudiant {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        private String identifiant;
        private String nom;
        private String prenom;
        private String email;
        private String moyenne;
        private String langue;
        private String certificat;
        private String classe;

        public Long getId() { return id; }
        public void setId(Long id) { this.id = id; }

        public String getClasse() {
            return classe;
        }

        public void setClasse(String classe) {
            this.classe = classe;
        }

        public String getNom() { return nom; }
        public void setNom(String nom) { this.nom = nom; }

        public String getPrenom() { return prenom; }
        public void setPrenom(String prenom) { this.prenom = prenom; }

        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }

        public String getMoyenne() { return moyenne; }
        public void setMoyenne(String moyenne) { this.moyenne = moyenne; }

        public String getLangue() { return langue; }
        public void setLangue(String langue) { this.langue = langue; }

        public String getCertificat() { return certificat; }
        public void setCertificat(String certificat) { this.certificat = certificat; }

        public String getIdentifiant() {
            return identifiant;
        }

        public void setIdentifiant(String identifiant) {
            this.identifiant = identifiant;
        }
    }
