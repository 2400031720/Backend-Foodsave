package com.foodsave.backend.entity;

import com.foodsave.backend.enums.FoodListingStatus;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "food_listings")
public class FoodListing {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "donor_id", nullable = false)
    @JsonIgnoreProperties({"password", "authorities", "accountNonExpired", "accountNonLocked", "credentialsNonExpired", "enabled"})
    private User donor;

    @Column(nullable = false)
    private String foodName;

    private String description;

    private String category;

    private int quantity;

    private String unit;

    private LocalDate expiryDate;

    private String pickupAddress;

    private String pickupTimeSlot;

    @Enumerated(EnumType.STRING)
    private FoodListingStatus status = FoodListingStatus.AVAILABLE;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    private LocalDateTime updatedAt;

    @PreUpdate
    protected void onUpdate() { updatedAt = LocalDateTime.now(); }

    public FoodListing() {}

    public static FoodListingBuilder builder() { return new FoodListingBuilder(); }

    public static class FoodListingBuilder {
        private Long id;
        private User donor;
        private String foodName;
        private String description;
        private String category;
        private int quantity;
        private String unit;
        private LocalDate expiryDate;
        private String pickupAddress;
        private String pickupTimeSlot;
        private FoodListingStatus status = FoodListingStatus.AVAILABLE;
        private LocalDateTime createdAt = LocalDateTime.now();
        private LocalDateTime updatedAt;

        public FoodListingBuilder donor(User donor) { this.donor = donor; return this; }
        public FoodListingBuilder foodName(String foodName) { this.foodName = foodName; return this; }
        public FoodListingBuilder description(String description) { this.description = description; return this; }
        public FoodListingBuilder category(String category) { this.category = category; return this; }
        public FoodListingBuilder quantity(int quantity) { this.quantity = quantity; return this; }
        public FoodListingBuilder unit(String unit) { this.unit = unit; return this; }
        public FoodListingBuilder expiryDate(LocalDate expiryDate) { this.expiryDate = expiryDate; return this; }
        public FoodListingBuilder pickupAddress(String pickupAddress) { this.pickupAddress = pickupAddress; return this; }
        public FoodListingBuilder pickupTimeSlot(String pickupTimeSlot) { this.pickupTimeSlot = pickupTimeSlot; return this; }
        public FoodListingBuilder status(FoodListingStatus status) { this.status = status; return this; }

        public FoodListing build() {
            FoodListing f = new FoodListing();
            f.id = this.id; f.donor = this.donor; f.foodName = this.foodName;
            f.description = this.description; f.category = this.category;
            f.quantity = this.quantity; f.unit = this.unit;
            f.expiryDate = this.expiryDate; f.pickupAddress = this.pickupAddress;
            f.pickupTimeSlot = this.pickupTimeSlot; f.status = this.status;
            f.createdAt = this.createdAt; f.updatedAt = this.updatedAt;
            return f;
        }
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public User getDonor() { return donor; }
    public void setDonor(User donor) { this.donor = donor; }
    public String getFoodName() { return foodName; }
    public void setFoodName(String foodName) { this.foodName = foodName; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public String getUnit() { return unit; }
    public void setUnit(String unit) { this.unit = unit; }
    public LocalDate getExpiryDate() { return expiryDate; }
    public void setExpiryDate(LocalDate expiryDate) { this.expiryDate = expiryDate; }
    public String getPickupAddress() { return pickupAddress; }
    public void setPickupAddress(String pickupAddress) { this.pickupAddress = pickupAddress; }
    public String getPickupTimeSlot() { return pickupTimeSlot; }
    public void setPickupTimeSlot(String pickupTimeSlot) { this.pickupTimeSlot = pickupTimeSlot; }
    public FoodListingStatus getStatus() { return status; }
    public void setStatus(FoodListingStatus status) { this.status = status; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}