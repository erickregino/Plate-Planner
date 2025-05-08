package com.example.plate_planner;

import android.os.Bundle;
import android.widget.CalendarView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.plate_planner.controller.CalendarController;

/**
 * Calendar activity that displays a calendar with "Today's Date" header and a summary of the calories
 * consumed this week. Tapping on a date in the calendar fires and intent to PlateActivity.
 * @author Evelynn Donaldson
 */

public class CalendarActivity extends AppCompatActivity {

    /**
     * Intent for passing tapped date in YYYY-MM-DD format from CalendarActivity to PlateActivity
     */
    public static final String EXTRA_SELECTED_DATE = "SELECTED_DATE";

    /**
     * Controller that contains that logic for populating the Today's date header, weekly calories, and
     * handling taps
     */
    private CalendarController controller;


    /**
     * Called when the activity is first created. Creates the layout, finds textviews for header and weekly
     * calories, and find calendarView widget. Constructs and initializes CalendarController
     *
     * @param savedInstanceState If the activity is being re-initialized after
     *     previously being shut down then this Bundle contains the data it most
     *     recently supplied in {@link #onSaveInstanceState}.  <b><i>Note: Otherwise it is null.</i></b>
     *
     */
    @Override
    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_calendar);

        //Today's Date Header
        TextView todayDate = findViewById(R.id.todayDate);
        TextView weeklyValue = findViewById(R.id.weeklyValue);
        TextView weeklyCarbsView = findViewById(R.id.weeklyCarbs);
        TextView weeklyProteinView = findViewById(R.id.weeklyProtein);
        TextView weeklyFatsView = findViewById(R.id.weeklyFat);
        TextView weeklySugarsView = findViewById(R.id.weeklySugars);
        CalendarView cv = findViewById(R.id.calendarView);

        controller = new CalendarController(
                this,
                todayDate,
                weeklyValue,
                cv,
                weeklyCarbsView,
                weeklyProteinView,
                weeklyFatsView,
                weeklySugarsView
        );
        controller.initialize();
    }

    /**
     * Called when the activity enters the resumed state. Override this so that
     * when the user navigates back to the calendar screen we refresh the weekly calories
     * total.
     */
    @Override
    protected void onResume() {
        super.onResume();
        controller.updateWeeklyCalories();
    }


}
