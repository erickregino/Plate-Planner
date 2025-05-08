package com.example.plate_planner.controller;

import android.content.Intent;
import android.widget.CalendarView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.plate_planner.CalendarActivity;
import com.example.plate_planner.PlatePlanActivity;
import com.example.plate_planner.model.FoodItem;


import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

/**
 * All non-UI logic for CalendarActivity. Displays header,
 * Handles calendarview taps to launch plateactivity.
 */

public class CalendarController {
    private final AppCompatActivity activity;
    private final TextView todayDate;
    private final TextView weeklyValue;
    private final CalendarView calendarView;
    private final TextView weeklyCarbsView;
    private final TextView weeklyProteinView;
    private final TextView weeklyFatsView;
    private final TextView weeklySugarsView;


    /**
     * Constructor for CalendarController
     * @param activity
     * @param todayDateView
     * @param weeklyValueView
     * @param calendarView
     * @param weeklyCarbsView
     * @param weeklyProteinView
     * @param weeklyFatsView
     * @param weeklySugarsView
     */
    public CalendarController(AppCompatActivity activity, TextView todayDateView, TextView weeklyValueView, CalendarView calendarView, TextView weeklyCarbsView, TextView weeklyProteinView, TextView weeklyFatsView, TextView weeklySugarsView) {
        this.activity = activity;
        this.todayDate = todayDateView;
        this.weeklyValue = weeklyValueView;
        this.calendarView = calendarView;
        this.weeklyCarbsView = weeklyCarbsView;
        this.weeklyProteinView = weeklyProteinView;
        this.weeklyFatsView = weeklyFatsView;
        this.weeklySugarsView = weeklySugarsView;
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
        SimpleDateFormat fmt = new SimpleDateFormat("yyyy-MM-dd", Locale.US);
        Calendar cal = Calendar.getInstance();
        cal.set(Calendar.DAY_OF_WEEK, cal.getFirstDayOfWeek());
        Date start = cal.getTime();
        cal.add(Calendar.DAY_OF_WEEK,6);
        Date end = cal.getTime();

        int totalCal = 0;
        double totalP = 0;
        double totalC = 0;
        double totalF = 0;
        double totalS = 0;

        for (FoodItem fi : FoodItem.getFoodItemList()){
            try{
                Date d = fmt.parse(fi.getDate());
                if(d!=null && !d.before(start) && !d.after(end)){
                    totalCal += fi.getCalories();
                    totalP += fi.getProtein();
                    totalC += fi.getCarbs();
                    totalF += fi.getFat();
                    totalS += fi.getSugars();
                }
            } catch (ParseException e){

            }
        }

        weeklyValue.setText(String.format(Locale.getDefault(), "Calories: %d", totalCal));
        weeklyCarbsView.setText(String.format(Locale.getDefault(), "Carbs: %.2f g", totalC));
        weeklyProteinView.setText(String.format(Locale.getDefault(), "Protein: %.2f g", totalP));
        weeklyFatsView.setText(String.format(Locale.getDefault(), "Fats: %.2f g", totalF));
        weeklySugarsView.setText(String.format(Locale.getDefault(), "Sugars: %.2f g", totalS));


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
                Intent intent = new Intent(activity, PlatePlanActivity.class);
                intent.putExtra(CalendarActivity.EXTRA_SELECTED_DATE, date);
                activity.startActivity(intent);
            }
        });
    }
}