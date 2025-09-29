package esprit.arijmobilite.controller;

import esprit.arijmobilite.entity.Offre;
import esprit.arijmobilite.entity.Admin;
import esprit.arijmobilite.service.OffreService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/api/offres")
public class OffreController {

    @Autowired
    private OffreService offreService;

    @GetMapping
    public List<Offre> getAll() {
        return offreService.findAll();
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody Offre offre) {
        try {
            Offre savedOffre = offreService.save(offre);
            return ResponseEntity.ok(savedOffre);
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", "Erreur lors de la création de l'offre: " + e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<Offre> get(@PathVariable Long id) {
        Offre offre = offreService.findById(id);
        if (offre == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(offre);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        try {
            offreService.delete(id);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody Offre offre) {
        try {
            offre.setId(id);
            Offre updatedOffre = offreService.save(offre);
            return ResponseEntity.ok(updatedOffre);
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", "Erreur lors de la mise à jour de l'offre: " + e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }

    @PostMapping(value = "/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> createWithImage(
            @RequestParam("universite") String universite,
            @RequestParam("pays") String pays,
            @RequestParam("niveau") String niveau,
            @RequestParam("langue") String langue,
            @RequestParam("description") String description,
            @RequestParam("nbrstudents") Integer nbrstudents,
            @RequestParam("endofoffer") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endofoffer,
            @RequestParam(value = "image", required = false) MultipartFile imageFile) {
        Map<String, String> error = new HashMap<>();
        try {
            System.out.println("Received: universite=" + universite + ", pays=" + pays + ", niveau=" + niveau +
                    ", langue=" + langue + ", description=" + description + ", nbrstudents=" + nbrstudents +
                    ", endofoffer=" + endofoffer);
            if (imageFile != null) {
                System.out.println("Image: name=" + imageFile.getOriginalFilename() +
                        ", contentType=" + imageFile.getContentType() +
                        ", size=" + imageFile.getSize());
            } else {
                System.out.println("No image provided");
            }

            // Validate required fields
            if (universite == null || universite.trim().isEmpty()) {
                error.put("error", "Université est requise");
                return ResponseEntity.badRequest().body(error);
            }
            if (pays == null || pays.trim().isEmpty()) {
                error.put("error", "Pays est requis");
                return ResponseEntity.badRequest().body(error);
            }
            if (niveau == null || niveau.trim().isEmpty()) {
                error.put("error", "Niveau est requis");
                return ResponseEntity.badRequest().body(error);
            }
            if (langue == null || langue.trim().isEmpty()) {
                error.put("error", "Langue est requise");
                return ResponseEntity.badRequest().body(error);
            }
            if (description == null || description.trim().isEmpty()) {
                error.put("error", "Description est requise");
                return ResponseEntity.badRequest().body(error);
            }
            if (nbrstudents == null || nbrstudents < 1) {
                error.put("error", "Nombre d'étudiants doit être >= 1");
                return ResponseEntity.badRequest().body(error);
            }
            if (endofoffer == null) {
                error.put("error", "Date limite est requise");
                return ResponseEntity.badRequest().body(error);
            }

            Offre offre = new Offre();
            offre.setUniversite(universite);
            offre.setPays(pays);
            offre.setNiveau(niveau);
            offre.setLangue(langue);
            offre.setDescription(description);
            offre.setNbrstudents(nbrstudents);
            offre.setEndofoffer(endofoffer);

            // Set a default Admin (replace with actual admin retrieval logic)
            Admin admin = new Admin();
            admin.setId(1L); // Hardcoded for testing; replace with proper admin lookup
            offre.setAdmin(admin);

            if (imageFile != null && !imageFile.isEmpty()) {
                String contentType = imageFile.getContentType();
                String fileName = imageFile.getOriginalFilename();
                if (contentType == null || !contentType.matches("image/(jpeg|png|jpg)")) {
                    error.put("error", "Le fichier doit être une image (JPEG/PNG)");
                    return ResponseEntity.badRequest().body(error);
                }
                if (imageFile.getSize() > 10 * 1024 * 1024) { // 10MB limit
                    error.put("error", "L'image ne doit pas dépasser 10 Mo");
                    return ResponseEntity.badRequest().body(error);
                }
                String uploadDir = System.getProperty("java.io.tmpdir") + "/uploads/";
                File dir = new File(uploadDir);
                if (!dir.exists()) {
                    if (!dir.mkdirs()) {
                        error.put("error", "Impossible de créer le dossier d'upload");
                        return ResponseEntity.badRequest().body(error);
                    }
                }
                String fileNameUnique = UUID.randomUUID().toString() + "_" + (fileName != null ? fileName : "image");
                File serverFile = new File(uploadDir + fileNameUnique);
                try {
                    imageFile.transferTo(serverFile);
                    offre.setImage(fileNameUnique);
                } catch (IOException e) {
                    error.put("error", "Erreur lors du traitement de l'image: " + e.getMessage());
                    return ResponseEntity.badRequest().body(error);
                }
            }

            Offre savedOffre = offreService.save(offre);
            return ResponseEntity.ok(savedOffre);
        } catch (Exception e) {
            error.put("error", "Erreur lors de la création de l'offre: " + e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }

    @GetMapping("/{id}/image")
    public ResponseEntity<byte[]> getImage(@PathVariable Long id) {
        Offre offre = offreService.findById(id);
        if (offre == null || offre.getImage() == null) {
            return ResponseEntity.notFound().build();
        }
        try {
            File imageFile = new File(System.getProperty("java.io.tmpdir") + "/uploads/" + offre.getImage());
            byte[] imageBytes = java.nio.file.Files.readAllBytes(imageFile.toPath());
            String contentType = offre.getImage().endsWith(".png") ? "image/png" : "image/jpeg";
            return ResponseEntity
                    .ok()
                    .header("Content-Type", contentType)
                    .body(imageBytes);
        } catch (IOException e) {
            return ResponseEntity.notFound().build();
        }
    }
}