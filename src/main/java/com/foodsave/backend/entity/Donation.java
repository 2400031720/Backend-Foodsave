package com.foodsave.backend.entity;
 
import com.foodsave.backend.enums.DonationStatus;
import jakarta.persistence.*;
import java.time.LocalDateTime;
 
@Entity
@Table(name = "donations")
public class Donation {
 
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
 
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "food_listing_id", nullable = false)
    private FoodListing foodListing;
 
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "recipient_id", nullable = false)
    private User recipient;
 
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "donor_id", nullable = false)
    private User donor;
 
    @Enumerated(EnumType.STRING)
    private DonationStatus status = DonationStatus.REQUESTED;
 
    private String recipientNote;
 
    @Column(nullable = false, updatable = false)
    private LocalDateTime requestedAt = LocalDateTime.now();
 
    private LocalDateTime respondedAt;
    private LocalDateTime completedAt;
 
    public Donation() {}
 
    public static DonationBuilder builder() { return new DonationBuilder(); }
 
    public static class DonationBuilder {
        private FoodListing foodListing;
        private User recipient;
        private User donor;
        private DonationStatus status = DonationStatus.REQUESTED;
        private String recipientNote;
        private LocalDateTime requestedAt = LocalDateTime.now();
 
        public DonationBuilder foodListing(FoodListing foodListing) { this.foodListing = foodListing; return this; }
        public DonationBuilder recipient(User recipient) { this.recipient = recipient; return this; }
        public DonationBuilder donor(User donor) { this.donor = donor; return this; }
        public DonationBuilder status(DonationStatus status) { this.status = status; return this; }
        public DonationBuilder recipientNote(String recipientNote) { this.recipientNote = recipientNote; return this; }
 
        public Donation build() {
            Donation d = new Donation();
            d.foodListing = this.foodListing; d.recipient = this.recipient;
            d.donor = this.donor; d.status = this.status;
            d.recipientNote = this.recipientNote; d.requestedAt = this.requestedAt;
            return d;
        }
    }
 
    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public FoodListing getFoodListing() { return foodListing; }
    public void setFoodListing(FoodListing foodListing) { this.foodListing = foodListing; }
    public User getRecipient() { return recipient; }
    public void setRecipient(User recipient) { this.recipient = recipient; }
    public User getDonor() { return donor; }
    public void setDonor(User donor) { this.donor = donor; }
    public DonationStatus getStatus() { return status; }
    public void setStatus(DonationStatus status) { this.status = status; }
    public String getRecipientNote() { return recipientNote; }
    public void setRecipientNote(String recipientNote) { this.recipientNote = recipientNote; }
    public LocalDateTime getRequestedAt() { return requestedAt; }
    public void setRequestedAt(LocalDateTime requestedAt) { this.requestedAt = requestedAt; }
    public LocalDateTime getRespondedAt() { return respondedAt; }
    public void setRespondedAt(LocalDateTime respondedAt) { this.respondedAt = respondedAt; }
    public LocalDateTime getCompletedAt() { return completedAt; }
    public void setCompletedAt(LocalDateTime completedAt) { this.completedAt = completedAt; }
}