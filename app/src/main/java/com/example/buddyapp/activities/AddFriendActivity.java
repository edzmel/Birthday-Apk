package com.example.buddyapp.activities;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Patterns;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.buddyapp.R;
import com.example.buddyapp.database.DatabaseHelper;
import com.example.buddyapp.models.Friend;
import com.example.buddyapp.utils.SessionManager;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

public class AddFriendActivity extends AppCompatActivity {
    
    private EditText etName, etPhone, etEmail, etDob;
    private RadioGroup rgGender;
    private RadioButton rbMale, rbFemale;
    private Button btnSave;
    private ProgressBar progressBar;
    
    private DatabaseHelper databaseHelper;
    private SessionManager sessionManager;
    private Calendar calendar;
    private int userId;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_friend);
        
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        
        sessionManager = new SessionManager(this);
        databaseHelper = DatabaseHelper.getInstance(this);
        userId = sessionManager.getUserId();
        calendar = Calendar.getInstance();
        
        initViews();
        
        etDob.setOnClickListener(v -> showDatePicker());
        btnSave.setOnClickListener(v -> saveFriend());
    }
    
    private void initViews() {
        etName = findViewById(R.id.etName);
        etPhone = findViewById(R.id.etPhone);
        etEmail = findViewById(R.id.etEmail);
        etDob = findViewById(R.id.etDob);
        rgGender = findViewById(R.id.rgGender);
        rbMale = findViewById(R.id.rbMale);
        rbFemale = findViewById(R.id.rbFemale);
        btnSave = findViewById(R.id.btnSave);
        progressBar = findViewById(R.id.progressBar);
    }
    
    private void showDatePicker() {
        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH);
        int day = calendar.get(Calendar.DAY_OF_MONTH);
        
        DatePickerDialog datePickerDialog = new DatePickerDialog(
                this,
                (view, selectedYear, selectedMonth, selectedDay) -> {
                    calendar.set(selectedYear, selectedMonth, selectedDay);
                    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
                    etDob.setText(sdf.format(calendar.getTime()));
                },
                year, month, day
        );
        
        datePickerDialog.show();
    }
    
    private void saveFriend() {
        String name = etName.getText().toString().trim();
        String phone = etPhone.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String dob = etDob.getText().toString().trim();


        int selectedGenderId = rgGender.getCheckedRadioButtonId();
        final String gender;
        if (selectedGenderId == R.id.rbMale) {
            gender = "Male";
        } else if (selectedGenderId == R.id.rbFemale) {
            gender = "Female";
        } else {
            gender = "";
        }
        // Validation
        if (TextUtils.isEmpty(name)) {
            etName.setError("Name is required");
            etName.requestFocus();
            return;
        }
        
        if (TextUtils.isEmpty(phone)) {
            etPhone.setError("Phone number is required");
            etPhone.requestFocus();
            return;
        }
        
        if (phone.length() < 10) {
            etPhone.setError("Please enter a valid phone number");
            etPhone.requestFocus();
            return;
        }
        
        if (!TextUtils.isEmpty(email) && !Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            etEmail.setError("Please enter a valid email");
            etEmail.requestFocus();
            return;
        }
        
        if (TextUtils.isEmpty(dob)) {
            Toast.makeText(this, "Please select date of birth", Toast.LENGTH_SHORT).show();
            return;
        }
        
        if (TextUtils.isEmpty(gender)) {
            Toast.makeText(this, "Please select gender", Toast.LENGTH_SHORT).show();
            return;
        }
        
        progressBar.setVisibility(View.VISIBLE);
        btnSave.setEnabled(false);
        
        // Save friend in background
        new Thread(() -> {
            Friend friend = new Friend(userId, name, gender, dob, phone, email);
            long friendId = databaseHelper.addFriend(friend);
            
            runOnUiThread(() -> {
                progressBar.setVisibility(View.GONE);
                btnSave.setEnabled(true);
                
                if (friendId > 0) {
                    Toast.makeText(AddFriendActivity.this, "Friend added successfully", Toast.LENGTH_SHORT).show();
                    finish();
                } else {
                    Toast.makeText(AddFriendActivity.this, "Failed to add friend", Toast.LENGTH_SHORT).show();
                }
            });
        }).start();
    }
    
    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
}
