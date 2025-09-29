package esprit.arijmobilite.entity;

public class FavouriteDTO {
    private Long id;
    private Long studentId;
    private Long offerId;

    // Constructor, getters, and setters
    public FavouriteDTO(Long id, Long studentId, Long offerId) {
        this.id = id;
        this.studentId = studentId;
        this.offerId = offerId;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getStudentId() { return studentId; }
    public void setStudentId(Long studentId) { this.studentId = studentId; }
    public Long getOfferId() { return offerId; }
    public void setOfferId(Long offerId) { this.offerId = offerId; }
}