package com.example.plate_planner;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.Gravity;
import android.view.animation.ScaleAnimation;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.example.plate_planner.model.FoodItem;
import com.example.plate_planner.model.PlatePlan;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/**
 * PlatePlanActivity allows users to take the food items from the FoodItemActivity
 * and displays them along with their total calories
 *
 * Erick Regino - Original implementation of plate UI, item-bubbling logic, nutrient summary,
 *                and button wiring
 * Evelynn Donaldson  - Added date functionality with "Today's Date" header and linking
 *                          plate to selected calendar date.
 *                      Added nutritional information card for entire plate.
 *                      Added ingredient count.
 *
 * @author Erick Regino
 * @author Evelynn Donaldson
 */
public class PlatePlanActivity extends AppCompatActivity {

    private FrameLayout plateContainer;
    private TextView item1TextView, item2TextView, item3TextView, totalCaloriesTextView;
    private TextView dailyCarbsTextView,
            dailyProteinTextView,
            dailyFatsTextView,
            dailySugarsTextView;
    private final int FOOD_DP = 100;

    private String selectedDate;

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_plateplan);

        TextView tvPlateDate = findViewById(R.id.tvPlateDate);
        String today = new SimpleDateFormat("EEEE, MMM d, yyyy", Locale.getDefault()).format(new Date());

        tvPlateDate.setText(today);

        selectedDate = getIntent().getStringExtra(CalendarActivity.EXTRA_SELECTED_DATE);

        /**
         * Gets all of the views from the XML files
         *
         */
        plateContainer        = findViewById(R.id.plateContainer);
        item1TextView         = findViewById(R.id.item1TextView);
        item2TextView         = findViewById(R.id.item2TextView);
        item3TextView         = findViewById(R.id.item3TextView);
        totalCaloriesTextView = findViewById(R.id.totalCaloriesTextView);

        dailyCarbsTextView    = findViewById(R.id.dailyCarbs);
        dailyProteinTextView  = findViewById(R.id.dailyProtein);
        dailyFatsTextView     = findViewById(R.id.dailyFats);
        dailySugarsTextView   = findViewById(R.id.dailySugars);

        Button backButton     = findViewById(R.id.backButton);
        Button addItemButton  = findViewById(R.id.addItemButton);

        backButton.setOnClickListener(v -> finish());

        plateContainer.post(this::updatePlateUI);
        // Set OnClickListener for the new button
        addItemButton.setOnClickListener(v -> {
            // Create an Intent to navigate to FoodItemActivity
            Intent intent = new Intent(PlatePlanActivity.this, FoodItemActivity.class);
            intent.putExtra(CalendarActivity.EXTRA_SELECTED_DATE, selectedDate);
            startActivity(intent);
        });

        plateContainer.post(this::updatePlateUI);
    }

    /**
     * Rebuilds the plate UI
     *
     */
    private void updatePlateUI() {
        plateContainer.removeAllViews();

        List<FoodItem> items = FoodItem.getFoodItemList();

        List<FoodItem> datedItems = new ArrayList<>();
        for (FoodItem f : items) {
            if (selectedDate.equals(f.getDate())) {
                datedItems.add(f);
            }
        }

        PlatePlan plan = new PlatePlan();
        for (FoodItem f : datedItems) {
            plan.addFoodItem(f);
        }
        int   totalCal   = plan.getTotalCalories();
        double totalC    = plan.getTotalCarbs();
        double totalP    = plan.getTotalProtein();
        double totalF    = plan.getTotalFat();
        double totalS    = plan.getTotalSugars();

        // Math for calculating the plate size
        float density = getResources().getDisplayMetrics().density;
        int foodPx  = Math.round(FOOD_DP * density);
        int platePx = plateContainer.getWidth();
        int center  = platePx / 2;
        int radius  = (platePx - foodPx) / 2;

        //Math for choosing food item placement
        int[] angles = { -90, 150, 30 };
        for (int i = 0; i < 3 && i < datedItems.size(); i++) {
            FoodItem item = datedItems.get(i);
            TextView foodView = new TextView(this);
            String label = String.format(
                    Locale.getDefault(),
                    "%s x%d",
                    item.getName(),
                    Integer.parseInt(
                            item.getServingSize()
                                    .substring(item.getServingSize().lastIndexOf(" x")+2)
                    )
            );
            foodView.setText(label);
            foodView.setBackgroundResource(R.drawable.item_circle_background);
            foodView.setGravity(Gravity.CENTER);
            foodView.setTextColor(Color.WHITE);

            double rad = Math.toRadians(angles[i]);
            int x = center + (int)(radius * Math.cos(rad)) - foodPx/2;
            int y = center + (int)(radius * Math.sin(rad)) - foodPx/2;

            FrameLayout.LayoutParams lp = new FrameLayout.LayoutParams(foodPx, foodPx);
            lp.leftMargin = x;
            lp.topMargin  = y;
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
                            .setPositiveButton("Yes", (d, w) -> {
                                FoodItem.getFoodItemList().remove(item);
                                updatePlateUI();
                            })
                            .setNegativeButton("No", null)
                            .show()
            );

            plateContainer.addView(foodView);
        }

        //Updates the items names
        item1TextView.setText("Item 1 — " + (datedItems.size() > 0 ? datedItems.get(0).getName() : ""));
        item2TextView.setText("Item 2 — " + (datedItems.size() > 1 ? datedItems.get(1).getName() : ""));
        item3TextView.setText("Item 3 — " + (datedItems.size() > 2 ? datedItems.get(2).getName() : ""));

        //Shows the total calories
        totalCaloriesTextView.setText(String.format(Locale.getDefault(), "Total calories: %d", totalCal));
        dailyCarbsTextView  .setText(String.format(Locale.getDefault(), "Carbs: %.2f g", totalC));
        dailyProteinTextView.setText(String.format(Locale.getDefault(), "Protein: %.2f g", totalP));
        dailyFatsTextView   .setText(String.format(Locale.getDefault(), "Fats: %.2f g", totalF));
        dailySugarsTextView .setText(String.format(Locale.getDefault(), "Sugars: %.2f g", totalS));
    }

    protected void onResume() {
        super.onResume();
        updatePlateUI();
    }
}
