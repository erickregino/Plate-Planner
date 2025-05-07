package com.example.plate_planner.model;

import android.content.Context;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a food item with nutritional information and allows the user to add it to the plate.
 * @author Sebastian Garcia
 */
public class FoodItem {
    private String name;
    private String servingSize;
    private double protein;
    private double fat;
    private double carbs;
    private double sugars;
    private int calories;
    private final String date;

    // Static list to hold added food items
    private static List<FoodItem> foodItemList = new ArrayList<>();

    /**
     * Constructor for initializing a FoodItem object
     *
     * @param name        The name of the food item
     * @param servingSize The serving size of the food item
     * @param protein     The amount of protein in grams
     * @param fat         The amount of fat in grams
     * @param carbs       The amount of carbohydrates in grams
     * @param sugars      The amount of sugars in grams
     * @param calories    The number of calories
     */
    public FoodItem(String name, String servingSize, double protein, double fat, double carbs, double sugars, int calories, String date) {
        this.name = name;
        this.servingSize = servingSize;
        this.protein = protein;
        this.fat = fat;
        this.carbs = carbs;
        this.sugars = sugars;
        this.calories = calories;
        this.date = date;
    }

    public String getName() {
        return name;
    }

    public String getServingSize() {
        return servingSize;
    }

    public double getProtein() {
        return protein;
    }

    public double getFat() {
        return fat;
    }

    public double getCarbs() {
        return carbs;
    }

    public double getSugars() {
        return sugars;
    }

    public int getCalories() {
        return calories;
    }

    public String getDate() {
        return date;
    }

    // Static Methods for Managing the Food Item List

    /**
     * Adds a food item to the static list.
     *
     * @param foodItem The food item to add
     */
    public static void addFoodItem(FoodItem foodItem) {
        foodItemList.add(foodItem);
    }

    /**
     * Retrieves the list of added food items.
     *
     * @return The list of added food items
     */
    public static List<FoodItem> getFoodItemList() {
        return foodItemList;
    }

    /**
     * Clears the list of added food items.
     */
    public static void clearFoodItemList() {
        foodItemList.clear();
    }

    /**
     * Finds a food item by name directly from the assets CSV file.
     *
     * @param context   The application context
     * @param fileName  The name of the CSV file in the assets folder
     * @param nameToFind The name of the food item to search for
     * @return A FoodItem object if found, otherwise null
     */
    public static FoodItem findFoodByName(Context context, String fileName, String nameToFind) {
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(context.getAssets().open(fileName)))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length == 7) {
                    try {
                        String name = data[0].trim();
                        String servingSize = data[1].trim();
                        double protein = Double.parseDouble(data[2].trim());
                        double fat = Double.parseDouble(data[3].trim());
                        double carbs = Double.parseDouble(data[4].trim());
                        double sugars = Double.parseDouble(data[5].trim());
                        int calories = Integer.parseInt(data[6].trim());

                        if (name.equalsIgnoreCase(nameToFind)) {
                            return new FoodItem(name, servingSize, protein, fat, carbs, sugars, calories,"");
                        }
                    } catch (NumberFormatException e) {
                        e.printStackTrace();
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }

    /**
     * Scales the nutritional values of the food item by a given quantity.
     *
     * @param quantity The quantity to scale by
     * @param date The date to assign foodItem to
     * @return A new FoodItem object with scaled nutritional values
     */
    public FoodItem scaleByQuantity(int quantity, String date) {
        return new FoodItem(
                this.name,
                this.servingSize + " x" + quantity,
                this.protein * quantity,
                this.fat * quantity,
                this.carbs * quantity,
                this.sugars * quantity,
                this.calories * quantity,
                date
        );
    }

    /**
     * Formats the food item's nutritional information as a string.
     *
     * @return A string containing the food items details
     */
    public String toString() {
        return name + " (" + servingSize + ")\n" +
                "Protein: " + protein + "g, " +
                "Fat: " + fat + "g, " +
                "Carbs: " + carbs + "g, " +
                "Sugars: " + sugars + "g, " +
                "Calories: " + calories;
    }
}