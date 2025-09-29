package esprit.arijmobilite.controller;

import esprit.arijmobilite.entity.Favourite;
import esprit.arijmobilite.service.FavouriteService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/favourites")
public class FavouriteController {

    private final FavouriteService favouriteService;

    public FavouriteController(FavouriteService favouriteService) {
        this.favouriteService = favouriteService;
    }

    @GetMapping("/{studentId}")
    public ResponseEntity<List<Favourite>> getByStudent(@PathVariable Long studentId) {
        return ResponseEntity.ok(favouriteService.getFavouritesByStudent(studentId));
    }

    @PostMapping
    public ResponseEntity<Favourite> add(@RequestParam Long studentId,
                                         @RequestParam Long offerId) {
        return ResponseEntity.ok(favouriteService.addFavourite(studentId, offerId));
    }

    @DeleteMapping("/{favouriteId}")
    public ResponseEntity<Void> remove(@PathVariable Long favouriteId) {
        favouriteService.removeFavourite(favouriteId);
        return ResponseEntity.noContent().build();
    }

    // New endpoint to check if an offer is favorited
    @GetMapping("/check")
    public ResponseEntity<Boolean> checkFavourite(@RequestParam Long studentId, @RequestParam Long offerId) {
        return ResponseEntity.ok(favouriteService.existsFavourite(studentId, offerId));
    }
}