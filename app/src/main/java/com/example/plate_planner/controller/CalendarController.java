package com.example.plate_planner.controller;

import android.content.Intent;
import android.widget.CalendarView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.plate_planner.CalendarActivity;
import com.example.plate_planner.PlatePlanActivity;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

/**
 * All non-UI logic for CalendarActivity. Displays header,
 * TODO display computed weekly-calories summary after plateactivity is completed
 * Handles calendarview taps to launch plateactivity.
 */

public class CalendarController {
    private final AppCompatActivity activity;
    private final TextView todayDate;
    private final TextView weeklyValue;
    private final CalendarView calendarView;


    /**
     * Constructor for CalendarController
     * @param activity
     * @param todayDateView
     * @param weeklyValueView
     * @param calendarView
     */
    public CalendarController(AppCompatActivity activity, TextView todayDateView, TextView weeklyValueView, CalendarView calendarView) {
        this.activity = activity;
        this.todayDate = todayDateView;
        this.weeklyValue = weeklyValueView;
        this.calendarView = calendarView;
    }

    /**
     * Initializes the controller by populating header, updating weekly calories summary, and setting up
     * calendar view date selection listener.
     */
    public void initialize(){
        todayHeader();
        updateWeeklyCalories();
        dateSelection();
    }

    /**
     * formats and displays today's date as a header with format "EEEE, MMM d, yyyy"
     */
    private void todayHeader(){
        String todayString= new SimpleDateFormat("EEEE, MMM d, yyyy", Locale.getDefault()).format(new Date());
        todayDate.setText(todayString);
    }

    /**
     * Sums up the calories from all FoorItems in memory and displays
     * "[total] cal". Called whenever you return to the calendar to refresh
     * the total count.
     */
    public void updateWeeklyCalories(){
        weeklyValue.setText("0 cal");

        int total = 0;
        for (com.example.plate_planner.model.FoodItem fi
                : com.example.plate_planner.model.FoodItem.getFoodItemList()) {
            total += fi.getCalories();
        }
        weeklyValue.setText(total + " cal");
    }


    /**
     * Set CalendarView OnDateChangeListener. When user selects a date it is formatted to
     * "YYYY-MM-DD" format and shows a toast for confirmation of the correct date.
     * Launches plate activity.
     */
    private void dateSelection(){
        calendarView.setOnDateChangeListener(new CalendarView.OnDateChangeListener(){
            @Override
                public void onSelectedDayChange(CalendarView view, int year, int month, int dayOfMonth) {
                    String date = String.format("%04d-%02d-%02d", year, month+1, dayOfMonth);
                    Toast.makeText(activity, "Selected: " +date, Toast.LENGTH_SHORT).show();
                    Intent intent = new Intent(activity, PlatePlanActivity.class);
                    intent.putExtra(CalendarActivity.EXTRA_SELECTED_DATE, date);
                    activity.startActivity(intent);
                }
        });
    }
}