package esprit.arijmobilite.controller;
import esprit.arijmobilite.entity.Candidature;
import esprit.arijmobilite.service.CandidatureService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/candidatures")
public class CandidatureController {

    @Autowired
    private CandidatureService candidatureService;

    @GetMapping
    public List<Candidature> getAll() {
        return candidatureService.findAll();
    }

    @PostMapping
    public Candidature create(@RequestBody Candidature candidature) {
        return candidatureService.save(candidature);
    }

    @GetMapping("/{id}")
    public Candidature get(@PathVariable Long id) {
        return candidatureService.findById(id);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        candidatureService.delete(id);
    }
}
