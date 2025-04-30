package com.example.plate_planner.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents the user's current plate or meal.
 *
 * @author Erick Regino
 */
public class PlatePlan {

    private List<FoodItem> foodItems;

    /**
     * Constructor initializes an empty plate.
     */
    public PlatePlan() {
        this.foodItems = new ArrayList<>();
    }

    /**
     * Add a FoodItem to the plate.
     *
     * @param item the FoodItem to add
     */
    public void addFoodItem(FoodItem item) {
        foodItems.add(item);
    }

    /**
     * Remove a FoodItem from the plate.
     *
     * @param item the FoodItem to remove
     */
    public void removeFoodItem(FoodItem item) {
        foodItems.remove(item);
    }

    /**
     * Clear all FoodItems from the plate.
     */
    public void clearPlate() {
        foodItems.clear();
    }

    /**
     * Calculate the total calories of all items on the plate.
     *
     * @return sum of calories
     */
    public int getTotalCalories() {
        int total = 0;
        // Sum up each item's calories
        for (FoodItem item : foodItems) {
            total += item.getCalories();
        }
        return total;
    }

    /**
     * Calculate the total protein of all items on the plate.
     *
     * @return sum of protein (g)
     */
    public double getTotalProtein() {
        double total = 0;
        // Sum up each item's protein
        for (FoodItem item : foodItems) {
            total += item.getProtein();
        }
        return total;
    }

    /**
     * Calculate the total fat of all items on the plate.
     *
     * @return sum of fat (g)
     */
    public double getTotalFat() {
        double total = 0;
        // Sum up each item's fat
        for (FoodItem item : foodItems) {
            total += item.getFat();
        }
        return total;
    }

    /**
     * Calculate the total carbohydrates of all items on the plate.
     *
     * @return sum of carbs (g)
     */
    public double getTotalCarbs() {
        double total = 0;
        // Sum up each item's carbs
        for (FoodItem item : foodItems) {
            total += item.getCarbs();
        }
        return total;
    }

    /**
     * Calculate the total sugars of all items on the plate.
     *
     * @return sum of sugars (g)
     */
    public double getTotalSugars() {
        double total = 0;
        // Sum up each item's sugars
        for (FoodItem item : foodItems) {
            total += item.getSugars();
        }
        return total;
    }

    /**
     * Expose the internal list for read-only purposes.
     *
     * @return the list of FoodItem on this plate
     */
    public List<FoodItem> getFoodItems() {
        return foodItems;
    }
}
