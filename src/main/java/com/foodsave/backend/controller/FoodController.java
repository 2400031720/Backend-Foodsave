package com.foodsave.backend.controller;

import com.foodsave.backend.entity.FoodListing;
import com.foodsave.backend.entity.User;
import com.foodsave.backend.enums.FoodListingStatus;
import com.foodsave.backend.repository.FoodListingRepository;
import com.foodsave.backend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/food")
@CrossOrigin(origins = "*")
public class FoodController {

    @Autowired
    private FoodListingRepository foodRepository;

    @Autowired
    private UserRepository userRepository;

    // ✅ CREATE FOOD
    @PostMapping
    public ResponseEntity<?> createFood(@RequestBody FoodListing food) {
        try {
            // 🔥 TEMP: using donor id = 2
            User donor = userRepository.findById(2L)
                    .orElseThrow(() -> new RuntimeException("User not found"));

            food.setDonor(donor);

            // ✅ SET DEFAULT STATUS
            food.setStatus(FoodListingStatus.AVAILABLE);

            FoodListing savedFood = foodRepository.save(food);

            return ResponseEntity.ok(savedFood);

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(500)
                    .body("Error: " + e.getMessage());
        }
    }

    // ✅ GET ALL FOOD
    @GetMapping
    public ResponseEntity<List<FoodListing>> getAllFood() {
        return ResponseEntity.ok(foodRepository.findAll());
    }

    // ✅ GET FOOD BY ID
    @GetMapping("/{id}")
    public ResponseEntity<?> getFoodById(@PathVariable Long id) {

        FoodListing food = foodRepository.findById(id).orElse(null);

        if (food == null) {
            return ResponseEntity.status(404).body("Food not found");
        }

        return ResponseEntity.ok(food);
    }

    // ✅ UPDATE FOOD
    @PutMapping("/{id}")
    public ResponseEntity<?> updateFood(
            @PathVariable Long id,
            @RequestBody FoodListing updatedFood
    ) {

        FoodListing food = foodRepository.findById(id).orElse(null);

        if (food == null) {
            return ResponseEntity.status(404).body("Food not found");
        }

        food.setFoodName(updatedFood.getFoodName());
        food.setDescription(updatedFood.getDescription());
        food.setCategory(updatedFood.getCategory());
        food.setQuantity(updatedFood.getQuantity());
        food.setUnit(updatedFood.getUnit());
        food.setExpiryDate(updatedFood.getExpiryDate());
        food.setPickupAddress(updatedFood.getPickupAddress());
        food.setPickupTimeSlot(updatedFood.getPickupTimeSlot());

        FoodListing saved = foodRepository.save(food);

        return ResponseEntity.ok(saved);
    }

    // ✅ DELETE FOOD
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteFood(@PathVariable Long id) {

        FoodListing food = foodRepository.findById(id).orElse(null);

        if (food == null) {
            return ResponseEntity.status(404).body("Food not found");
        }

        foodRepository.delete(food);

        return ResponseEntity.ok("Food deleted successfully");
    }

    // ✅ REQUEST FOOD
    @PostMapping("/request/{foodId}/{userId}")
    public ResponseEntity<?> requestFood(
            @PathVariable Long foodId,
            @PathVariable Long userId
    ) {
        try {
            FoodListing food = foodRepository.findById(foodId)
                    .orElseThrow(() -> new RuntimeException("Food not found"));

            User user = userRepository.findById(userId)
                    .orElseThrow(() -> new RuntimeException("User not found"));

            // ❌ prevent same user requesting own food
            if (food.getDonor().getId().equals(userId)) {
                return ResponseEntity.badRequest()
                        .body("You cannot request your own food");
            }

            // ✅ UPDATE STATUS
            food.setStatus(FoodListingStatus.RESERVED);

            foodRepository.save(food);

            return ResponseEntity.ok("Food request sent successfully");

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(500)
                    .body("Error: " + e.getMessage());
        }
    }

    // 🔥 NEW: ACCEPT / REJECT REQUEST
    @PutMapping("/status/{foodId}/{status}")
    public ResponseEntity<?> updateFoodStatus(
            @PathVariable Long foodId,
            @PathVariable String status
    ) {
        try {
            FoodListing food = foodRepository.findById(foodId)
                    .orElseThrow(() -> new RuntimeException("Food not found"));

            // ✅ Convert string → enum
            FoodListingStatus newStatus =
                    FoodListingStatus.valueOf(status.toUpperCase());

            food.setStatus(newStatus);

            foodRepository.save(food);

            return ResponseEntity.ok("Food status updated to " + newStatus);

        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest()
                    .body("Invalid status. Use COMPLETED or EXPIRED");

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(500)
                    .body("Error: " + e.getMessage());
        }
    }
}