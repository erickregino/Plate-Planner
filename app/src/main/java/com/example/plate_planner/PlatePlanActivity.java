package com.example.plate_planner;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.animation.ScaleAnimation;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.example.plate_planner.model.FoodItem;

import java.util.List;

/**
 * PlatePlanActivity allows users to take the food items from the FoodItemActivity and displays them along with their total calories
 *
 * @author Erick Regino
 */
public class PlatePlanActivity extends AppCompatActivity {

    private FrameLayout plateContainer;
    private TextView item1TextView, item2TextView, item3TextView, totalCaloriesTextView;
    private final int FOOD_DP = 100;


    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_plateplan);

        /**
         * Gets all of the views from the XML files
         *
         */
        plateContainer        = findViewById(R.id.plateContainer);
        item1TextView         = findViewById(R.id.item1TextView);
        item2TextView         = findViewById(R.id.item2TextView);
        item3TextView         = findViewById(R.id.item3TextView);
        totalCaloriesTextView = findViewById(R.id.totalCaloriesTextView);
        Button backButton     = findViewById(R.id.backButton);
        Button addFoodItemButton = findViewById(R.id.addFoodItemButton);
        backButton.setOnClickListener(v -> finish());
        plateContainer.post(this::updatePlateUI);


        // Set OnClickListener for the new button
        addFoodItemButton.setOnClickListener(v -> {
            // Create an Intent to navigate to FoodItemActivity
            Intent intent = new Intent(PlatePlanActivity.this, FoodItemActivity.class);
            startActivity(intent);
        });
    }

    /**
     * Rebuilds the plate UI
     *
     */
    private void updatePlateUI() {

        plateContainer.removeAllViews();

        List<FoodItem> items = FoodItem.getFoodItemList();
        int totalCalories = 0;
        for (FoodItem f : items) {
            totalCalories += f.getCalories();
        }

        // Math for calculating the plate size
        float density = getResources().getDisplayMetrics().density;
        int foodPx  = Math.round(FOOD_DP * density);
        int platePx = plateContainer.getWidth();
        int center  = platePx / 2;
        int radius  = (platePx - foodPx) / 2;


        //Math for choosing food item placement
        int[] angles = { -90, 150, 30 };
        for (int i = 0; i < 3 && i < items.size(); i++) {
            FoodItem item = items.get(i);
            TextView foodView = new TextView(this);
            foodView.setText(item.getName());
            foodView.setBackgroundResource(R.drawable.item_circle_background);
            foodView.setGravity(Gravity.CENTER);
            foodView.setTextColor(Color.WHITE);

            double rad = Math.toRadians(angles[i]);
            int itemCenterX = center + (int)(radius * Math.cos(rad));
            int itemCenterY = center + (int)(radius * Math.sin(rad));

            int left = itemCenterX - (foodPx/2);
            int top  = itemCenterY - (foodPx/2);
            FrameLayout.LayoutParams lp = new FrameLayout.LayoutParams(foodPx, foodPx);
            lp.leftMargin = left;
            lp.topMargin  = top;
            foodView.setLayoutParams(lp);

            ScaleAnimation anim = new ScaleAnimation(
                    0f, 1f, 0f, 1f,
                    ScaleAnimation.RELATIVE_TO_SELF, 0.5f,
                    ScaleAnimation.RELATIVE_TO_SELF, 0.5f
            );
            anim.setDuration(300);
            foodView.startAnimation(anim);


            //Conformation for removal of item dialog
            foodView.setOnClickListener(v ->
                    new AlertDialog.Builder(this)
                            .setTitle("Remove Item")
                            .setMessage("Remove " + item.getName() + " from your plate?")
                            .setPositiveButton("Yes", (d,w) -> {
                                FoodItem.getFoodItemList().remove(item);
                                updatePlateUI();  // rebuild
                            })
                            .setNegativeButton("No", null)
                            .show()
            );
            plateContainer.addView(foodView);
        }

        //Updates the items names
        item1TextView.setText("Item 1 — " + (items.size()>0 ? items.get(0).getName() : ""));
        item2TextView.setText("Item 2 — " + (items.size()>1 ? items.get(1).getName() : ""));
        item3TextView.setText("Item 3 — " + (items.size()>2 ? items.get(2).getName() : ""));

        //Shows the total calories
        totalCaloriesTextView.setText("Total calories: " + totalCalories);
    }

    protected void onResume() {
        super.onResume();
        updatePlateUI();
    }
}
