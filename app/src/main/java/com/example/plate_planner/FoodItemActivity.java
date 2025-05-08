package com.example.plate_planner;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import com.example.plate_planner.controller.FoodItemController;
/**
 * FoodItemActivity allows users to search for food items and view their details.
 * @author Sebastian Garcia
 */
public class FoodItemActivity extends AppCompatActivity {
    private EditText searchEditText, quantityEditText;
    private Button searchButton, addToPlateButton;
    private TextView foodNameTextView, foodServingSizeTextView, foodCaloriesTextView, foodCarbsTextView, foodProteinTextView, foodFatTextView, foodSugarTextView;

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_fooditem);

        Button backButton = findViewById(R.id.backButton);
        backButton.setOnClickListener(v -> finish());

        searchEditText = findViewById(R.id.searchEditText);
        quantityEditText = findViewById(R.id.quantityEditText);
        searchButton = findViewById(R.id.searchButton);
        addToPlateButton = findViewById(R.id.addToPlateButton);

        foodNameTextView = findViewById(R.id.foodNameTextView);
        foodServingSizeTextView = findViewById(R.id.foodServingSizeTextView);
        foodCaloriesTextView = findViewById(R.id.foodCaloriesTextView);
        foodCarbsTextView = findViewById(R.id.foodCarbsTextView);
        foodProteinTextView = findViewById(R.id.foodProteinTextView);
        foodFatTextView = findViewById(R.id.foodFatTextView);
        foodSugarTextView = findViewById(R.id.foodSugarTextView);

        String date = getIntent().getStringExtra(CalendarActivity.EXTRA_SELECTED_DATE);

        new FoodItemController(
                this,
                searchEditText,
                quantityEditText,
                searchButton,
                addToPlateButton,
                foodNameTextView,
                foodServingSizeTextView,
                foodCaloriesTextView,
                foodCarbsTextView,
                foodProteinTextView,
                foodFatTextView,
                foodSugarTextView,
                date
        );
    }
}