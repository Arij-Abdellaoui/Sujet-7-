        package esprit.arijmobilite.controller;


        import esprit.arijmobilite.entity.Etudiant;
        import esprit.arijmobilite.service.EtudiantService;
        import org.springframework.beans.factory.annotation.Autowired;
        import org.springframework.http.HttpStatus;
        import org.springframework.http.ResponseEntity;
        import org.springframework.web.bind.annotation.*;
        import org.springframework.web.multipart.MultipartFile;

        import java.util.List;

        @RestController
        @RequestMapping("/api/etudiants")
        public class EtudiantController {

            @Autowired
            private EtudiantService etudiantService;

            @GetMapping
            public List<Etudiant> getAll() {
                return etudiantService.findAll();
            }

            @PostMapping
            public Etudiant create(@RequestBody Etudiant etudiant) {
                return etudiantService.save(etudiant);
            }

            @GetMapping("/{id}")
            public Etudiant get(@PathVariable Long id) {
                return etudiantService.findById(id);
            }

            @DeleteMapping("/{id}")
            public void delete(@PathVariable Long id) {
                etudiantService.delete(id);
            }

            @GetMapping("/identifiant/{identifiant}")
            public ResponseEntity<Etudiant> getByIdentifiant(@PathVariable String identifiant) {
                Etudiant etudiant = etudiantService.findByIdentifiant(identifiant);
                if (etudiant != null) {
                    return ResponseEntity.ok(etudiant);
                } else {
                    return ResponseEntity.notFound().build();
                }
            }
            @PutMapping("/{id}")
            public Etudiant update(@PathVariable Long id, @RequestBody Etudiant etudiant) {
                Etudiant existing = etudiantService.findById(id);
                if (existing == null) {
                    throw new RuntimeException("Étudiant introuvable avec ID : " + id);
                }

                // Met à jour les champs
                existing.setIdentifiant(etudiant.getIdentifiant());
                existing.setNom(etudiant.getNom());
                existing.setPrenom(etudiant.getPrenom());
                existing.setEmail(etudiant.getEmail());
                existing.setMoyenne(etudiant.getMoyenne());
                existing.setLangue(etudiant.getLangue());
                existing.setCertificat(etudiant.getCertificat());
                existing.setClasse(etudiant.getClasse());

                return etudiantService.save(existing);
            }



            // Endpoint pour importer le fichier Excel
            @PostMapping("/import")
            public ResponseEntity<String> importExcel(@RequestParam("file") MultipartFile file) {
                String message = etudiantService.importExcel(file);
                if (message.equals("Import réussi !")) {
                    return ResponseEntity.ok(message);
                } else {
                    return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(message);
                }
            }
        }
