package com.example.buddyapp.activities;

import android.content.res.Configuration;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.buddyapp.R;
import com.example.buddyapp.database.DatabaseHelper;
import com.example.buddyapp.utils.SessionManager;
import com.github.mikephil.charting.charts.BarChart;
import com.github.mikephil.charting.charts.PieChart;
import com.github.mikephil.charting.components.Description;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.data.PieData;
import com.github.mikephil.charting.data.PieDataSet;
import com.github.mikephil.charting.data.PieEntry;
import com.github.mikephil.charting.formatter.IndexAxisValueFormatter;
import com.github.mikephil.charting.formatter.ValueFormatter;
import com.github.mikephil.charting.utils.ColorTemplate;

import java.util.ArrayList;

public class ReportsActivity extends AppCompatActivity {
    
    private PieChart pieChart;
    private BarChart barChart;
    private TextView tvGenderStats, tvBirthdayStats;
    private ProgressBar progressBar;
    
    private DatabaseHelper databaseHelper;
    private SessionManager sessionManager;
    private int userId;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reports);
        
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        
        sessionManager = new SessionManager(this);
        databaseHelper = DatabaseHelper.getInstance(this);
        userId = sessionManager.getUserId();
        
        initViews();
        loadReports();
    }
    
    private void initViews() {
        pieChart = findViewById(R.id.pieChart);
        barChart = findViewById(R.id.barChart);
        tvGenderStats = findViewById(R.id.tvGenderStats);
        tvBirthdayStats = findViewById(R.id.tvBirthdayStats);
        progressBar = findViewById(R.id.progressBar);
    }
    
    private void loadReports() {
        progressBar.setVisibility(View.VISIBLE);
        
        new Thread(() -> {
            int maleCount = databaseHelper.getMaleCount(userId);
            int femaleCount = databaseHelper.getFemaleCount(userId);
            int[] birthdayCounts = databaseHelper.getBirthdayCountsByMonth(userId);
            
            runOnUiThread(() -> {
                progressBar.setVisibility(View.GONE);
                
                final int currentNightMode = getResources().getConfiguration().uiMode & Configuration.UI_MODE_NIGHT_MASK;
                final boolean isDarkMode = currentNightMode == Configuration.UI_MODE_NIGHT_YES;
                
                setupGenderPieChart(maleCount, femaleCount, isDarkMode);
                setupBirthdayBarChart(birthdayCounts, isDarkMode);
                
                tvGenderStats.setText(String.format("Male: %d | Female: %d | Total: %d", 
                        maleCount, femaleCount, maleCount + femaleCount));
                
                int totalBirthdays = 0;
                for (int count : birthdayCounts) {
                    totalBirthdays += count;
                }
                tvBirthdayStats.setText(String.format("Total Friends with Birthdays: %d", totalBirthdays));
            });
        }).start();
    }
    
    private void setupGenderPieChart(int maleCount, int femaleCount, boolean isDarkMode) {
        ArrayList<PieEntry> entries = new ArrayList<>();
        
        if (maleCount > 0) {
            entries.add(new PieEntry(maleCount, "Male"));
        }
        if (femaleCount > 0) {
            entries.add(new PieEntry(femaleCount, "Female"));
        }
        
        if (entries.isEmpty()) {
            pieChart.setVisibility(View.GONE);
            return;
        }
        
        PieDataSet dataSet = new PieDataSet(entries, "Gender Distribution");
        
        // Set colors
        ArrayList<Integer> colors = new ArrayList<>();
        colors.add(Color.rgb(66, 165, 245)); // Blue for Male
        colors.add(Color.rgb(239, 83, 80));  // Red for Female
        dataSet.setColors(colors);
        
        dataSet.setValueTextSize(12f);
        dataSet.setValueTextColor(Color.WHITE);
        dataSet.setValueFormatter(new ValueFormatter() {
            @Override
            public String getFormattedValue(float value) {
                return String.valueOf((int) value);
            }
        });
        
        PieData data = new PieData(dataSet);
        pieChart.setData(data);
        
        Description description = new Description();
        description.setText("Gender Distribution of Friends");
        description.setTextSize(12f);
        description.setTextColor(isDarkMode ? Color.WHITE : Color.BLACK);
        pieChart.setDescription(description);
        
        pieChart.setDrawHoleEnabled(true);
        pieChart.setHoleColor(isDarkMode ? Color.DKGRAY : Color.WHITE);
        pieChart.setTransparentCircleRadius(58f);
        pieChart.setEntryLabelTextSize(12f);
        pieChart.setEntryLabelColor(isDarkMode ? Color.WHITE : Color.BLACK);
        
        pieChart.getLegend().setTextColor(isDarkMode ? Color.WHITE : Color.BLACK);
        
        pieChart.animateY(1000);
        pieChart.invalidate();
    }
    
    private void setupBirthdayBarChart(int[] birthdayCounts, boolean isDarkMode) {
        ArrayList<BarEntry> entries = new ArrayList<>();
        String[] months = {"Jan", "Feb", "Mar", "Apr", "May", "Jun", 
                          "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"};
        
        for (int i = 0; i < birthdayCounts.length; i++) {
            entries.add(new BarEntry(i, birthdayCounts[i]));
        }
        
        BarDataSet dataSet = new BarDataSet(entries, "Birthdays by Month");
        dataSet.setColors(ColorTemplate.MATERIAL_COLORS);
        dataSet.setValueTextSize(10f);
        dataSet.setValueTextColor(isDarkMode ? Color.WHITE : Color.BLACK);
        dataSet.setValueFormatter(new ValueFormatter() {
            @Override
            public String getFormattedValue(float value) {
                return String.valueOf((int) value);
            }
        });
        
        BarData data = new BarData(dataSet);
        data.setBarWidth(0.9f);
        barChart.setData(data);
        
        Description description = new Description();
        description.setText("Birthday Distribution by Month");
        description.setTextSize(12f);
        description.setTextColor(isDarkMode ? Color.WHITE : Color.BLACK);
        barChart.setDescription(description);
        
        XAxis xAxis = barChart.getXAxis();
        xAxis.setValueFormatter(new IndexAxisValueFormatter(months));
        xAxis.setPosition(XAxis.XAxisPosition.BOTTOM);
        xAxis.setGranularity(1f);
        xAxis.setGranularityEnabled(true);
        xAxis.setDrawGridLines(false);
        xAxis.setTextColor(isDarkMode ? Color.WHITE : Color.BLACK);
        
        barChart.getAxisLeft().setGranularity(1f);
        barChart.getAxisLeft().setAxisMinimum(0f);
        barChart.getAxisLeft().setTextColor(isDarkMode ? Color.WHITE : Color.BLACK);
        barChart.getAxisRight().setEnabled(false);
        
        barChart.getLegend().setTextColor(isDarkMode ? Color.WHITE : Color.BLACK);
        
        barChart.setFitBars(true);
        barChart.animateY(1000);
        barChart.invalidate();
    }
    
    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
}
