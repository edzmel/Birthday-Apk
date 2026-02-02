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

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

public class EditFriendActivity extends AppCompatActivity {
    
    private EditText etName, etPhone, etEmail, etDob;
    private RadioGroup rgGender;
    private RadioButton rbMale, rbFemale;
    private Button btnUpdate;
    private ProgressBar progressBar;
    
    private DatabaseHelper databaseHelper;
    private Calendar calendar;
    private Friend friend;
    private int friendId;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_friend);
        
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        
        databaseHelper = DatabaseHelper.getInstance(this);
        calendar = Calendar.getInstance();
        
        friendId = getIntent().getIntExtra("friend_id", -1);
        if (friendId == -1) {
            Toast.makeText(this, "Error loading friend data", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }
        
        initViews();
        loadFriendData();
        
        etDob.setOnClickListener(v -> showDatePicker());
        btnUpdate.setOnClickListener(v -> updateFriend());
    }
    
    private void initViews() {
        etName = findViewById(R.id.etName);
        etPhone = findViewById(R.id.etPhone);
        etEmail = findViewById(R.id.etEmail);
        etDob = findViewById(R.id.etDob);
        rgGender = findViewById(R.id.rgGender);
        rbMale = findViewById(R.id.rbMale);
        rbFemale = findViewById(R.id.rbFemale);
        btnUpdate = findViewById(R.id.btnUpdate);
        progressBar = findViewById(R.id.progressBar);
    }
    
    private void loadFriendData() {
        progressBar.setVisibility(View.VISIBLE);
        
        new Thread(() -> {
            friend = databaseHelper.getFriend(friendId);
            
            runOnUiThread(() -> {
                progressBar.setVisibility(View.GONE);
                
                if (friend != null) {
                    etName.setText(friend.getName());
                    etPhone.setText(friend.getPhone());
                    etEmail.setText(friend.getEmail());
                    etDob.setText(friend.getDateOfBirth());
                    
                    if ("Male".equals(friend.getGender())) {
                        rbMale.setChecked(true);
                    } else {
                        rbFemale.setChecked(true);
                    }
                } else {
                    Toast.makeText(EditFriendActivity.this, "Friend not found", Toast.LENGTH_SHORT).show();
                    finish();
                }
            });
        }).start();
    }
    
    private void showDatePicker() {
        String[] dateParts = etDob.getText().toString().split("-");
        int year = dateParts.length > 0 ? Integer.parseInt(dateParts[0]) : calendar.get(Calendar.YEAR);
        int month = dateParts.length > 1 ? Integer.parseInt(dateParts[1]) - 1 : calendar.get(Calendar.MONTH);
        int day = dateParts.length > 2 ? Integer.parseInt(dateParts[2]) : calendar.get(Calendar.DAY_OF_MONTH);
        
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
    
    private void updateFriend() {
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
        btnUpdate.setEnabled(false);
        
        // Update friend in background
        new Thread(() -> {
            friend.setName(name);
            friend.setGender(gender);
            friend.setDateOfBirth(dob);
            friend.setPhone(phone);
            friend.setEmail(email);
            
            int rowsAffected = databaseHelper.updateFriend(friend);
            
            runOnUiThread(() -> {
                progressBar.setVisibility(View.GONE);
                btnUpdate.setEnabled(true);
                
                if (rowsAffected > 0) {
                    Toast.makeText(EditFriendActivity.this, "Friend updated successfully", Toast.LENGTH_SHORT).show();
                    finish();
                } else {
                    Toast.makeText(EditFriendActivity.this, "Failed to update friend", Toast.LENGTH_SHORT).show();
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
