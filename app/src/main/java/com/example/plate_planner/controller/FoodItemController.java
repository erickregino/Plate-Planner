package com.example.plate_planner.controller;

import android.content.Context;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.example.plate_planner.model.FoodItem;


/**
 * Controller for handling interactions in the FoodItemActivity.
 * @author Sebastian Garcia
 */
public class FoodItemController implements View.OnClickListener {
    private Context context;
    private EditText searchEditText, quantityEditText;
    private TextView foodNameTextView, foodServingSizeTextView, foodCaloriesTextView, foodCarbsTextView, foodProteinTextView, foodFatTextView, foodSugarTextView;
    private Button searchButton, addToPlateButton;

    private FoodItem currentlyDisplayedFood;

    private final String selectedDate;

    /**
     * Constructor to initialize UI components and set up listeners.
     *
     * @param context             The application context
     * @param searchEditText      The EditText for entering food name
     * @param quantityEditText    The EditText for entering quantity
     * @param searchButton        The button to trigger food search
     * @param addToPlateButton    The button to add food to the plate
     * @param foodNameTextView    The TextView to display food name
     * @param foodServingSizeTextView The TextView to display serving size
     * @param foodCaloriesTextView   The TextView to display calories
     * @param foodCarbsTextView      The TextView to display carbs
     * @param foodProteinTextView    The TextView to display protein
     * @param foodFatTextView        The TextView to display fat
     * @param foodSugarTextView      The TextView to display sugars
     * @param selectedDate        The String for calendar date
     */


    public FoodItemController(Context context,
                              EditText searchEditText, EditText quantityEditText, Button searchButton, Button addToPlateButton,
                              TextView foodNameTextView, TextView foodServingSizeTextView,
                              TextView foodCaloriesTextView, TextView foodCarbsTextView,
                              TextView foodProteinTextView, TextView foodFatTextView, TextView foodSugarTextView, String selectedDate) {
        this.context = context;
        this.searchEditText = searchEditText;
        this.quantityEditText = quantityEditText;
        this.searchButton = searchButton;
        this.addToPlateButton = addToPlateButton;
        this.foodNameTextView = foodNameTextView;
        this.foodServingSizeTextView = foodServingSizeTextView;
        this.foodCaloriesTextView = foodCaloriesTextView;
        this.foodCarbsTextView = foodCarbsTextView;
        this.foodProteinTextView = foodProteinTextView;
        this.foodFatTextView = foodFatTextView;
        this.foodSugarTextView = foodSugarTextView;
        this.selectedDate = selectedDate;

        this.searchButton.setOnClickListener(this);
        this.addToPlateButton.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        if (v == searchButton) {
            handleSearch();
        } else if (v == addToPlateButton) {
            addFoodToPlate();
        }
    }

    /**
     * Handles the search functionality for food items.
     */
    private void handleSearch() {
        String userInput = searchEditText.getText().toString().trim();

        if (userInput.isEmpty()) {
            Toast.makeText(context, "Please enter a food name to search.", Toast.LENGTH_SHORT).show();
            return;
        }

        FoodItem foundFood = FoodItem.findFoodByName(context, "fooditem.csv", userInput);

        if (foundFood != null) {
            currentlyDisplayedFood = foundFood;
            displayFoodDetails(foundFood);
            Toast.makeText(context, "Food item found!", Toast.LENGTH_SHORT).show();
        } else {
            currentlyDisplayedFood = null;
            clearFoodDetails();
            Toast.makeText(context, "Food item not found!", Toast.LENGTH_SHORT).show();
        }
    }

    /**
     * Adds the currently displayed food item to the plate after scaling by quantity.
     */
    private void addFoodToPlate() {
        if (currentlyDisplayedFood != null) {
            String quantityStr = quantityEditText.getText().toString().trim();
            int quantity = 1; // Default quantity is 1
            try {
                quantity = Integer.parseInt(quantityStr);
                if (quantity <= 0) {
                    Toast.makeText(context, "Quantity must be greater than 0.", Toast.LENGTH_SHORT).show();
                    return;
                }
            } catch (NumberFormatException e) {
                Toast.makeText(context, "Invalid quantity. Using default quantity of 1.", Toast.LENGTH_SHORT).show();
            }


            String date = selectedDate;
            // Scale the food item by the entered quantity
            FoodItem scaledFood = currentlyDisplayedFood.scaleByQuantity(quantity, date);

            // Add the scaled food item to the FoodItem model's static list
            FoodItem.addFoodItem(scaledFood);

            Toast.makeText(context, scaledFood.getName() + " x" + quantity + " added to your plate!", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(context, "No food item selected to add.", Toast.LENGTH_SHORT).show();
        }
    }

    /**
     * Displays the details of the given food item in the UI.
     *
     * @param foodItem The food item to display
     */
    private void displayFoodDetails(FoodItem foodItem) {
        foodNameTextView.setText("Name: " + foodItem.getName());
        foodServingSizeTextView.setText("Serving Size: " + foodItem.getServingSize());
        foodCaloriesTextView.setText("Calories: " + foodItem.getCalories());
        foodCarbsTextView.setText("Carbs: " + foodItem.getCarbs() + "g");
        foodProteinTextView.setText("Protein: " + foodItem.getProtein() + "g");
        foodFatTextView.setText("Fat: " + foodItem.getFat() + "g");
        foodSugarTextView.setText("Sugars: " + foodItem.getSugars() + "g");
    }

    /**
     * Clears the food details from the UI.
     */
    private void clearFoodDetails() {
        foodNameTextView.setText("Name: N/A");
        foodServingSizeTextView.setText("Serving Size: N/A");
        foodCaloriesTextView.setText("Calories: N/A");
        foodCarbsTextView.setText("Carbs: N/A");
        foodProteinTextView.setText("Protein: N/A");
        foodFatTextView.setText("Fat: N/A");
        foodSugarTextView.setText("Sugars: N/A");
    }
}