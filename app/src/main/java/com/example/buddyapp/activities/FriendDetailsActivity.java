package com.example.buddyapp.activities;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.buddyapp.R;
import com.example.buddyapp.database.DatabaseHelper;
import com.example.buddyapp.models.Friend;
import com.example.buddyapp.utils.WhatsAppHelper;

public class FriendDetailsActivity extends AppCompatActivity {
    
    private TextView tvName, tvGender, tvDob, tvPhone, tvEmail, tvBirthdayStatus;
    private Button btnSendWish;
    private ProgressBar progressBar;
    
    private DatabaseHelper databaseHelper;
    private Friend friend;
    private int friendId;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_friend_details);
        
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        
        databaseHelper = DatabaseHelper.getInstance(this);
        
        friendId = getIntent().getIntExtra("friend_id", -1);
        if (friendId == -1) {
            Toast.makeText(this, "Error loading friend data", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }
        
        initViews();
        loadFriendData();
        
        btnSendWish.setOnClickListener(v -> {
            WhatsAppHelper.sendBirthdayWish(this, friend.getPhone(), friend.getName());
            databaseHelper.addBirthdayWish(friend.getId(), "manual");
        });
    }
    
    private void initViews() {
        tvName = findViewById(R.id.tvName);
        tvGender = findViewById(R.id.tvGender);
        tvDob = findViewById(R.id.tvDob);
        tvPhone = findViewById(R.id.tvPhone);
        tvEmail = findViewById(R.id.tvEmail);
        tvBirthdayStatus = findViewById(R.id.tvBirthdayStatus);
        btnSendWish = findViewById(R.id.btnSendWish);
        progressBar = findViewById(R.id.progressBar);
    }
    
    private void loadFriendData() {
        progressBar.setVisibility(View.VISIBLE);
        
        new Thread(() -> {
            friend = databaseHelper.getFriend(friendId);
            
            runOnUiThread(() -> {
                progressBar.setVisibility(View.GONE);
                
                if (friend != null) {
                    tvName.setText(friend.getName());
                    tvGender.setText(friend.getGender());
                    tvDob.setText(friend.getDateOfBirth());
                    tvPhone.setText(friend.getPhone());
                    tvEmail.setText(friend.getEmail() != null ? friend.getEmail() : "Not provided");
                    
                    if (friend.isBirthdayToday()) {
                        tvBirthdayStatus.setVisibility(View.VISIBLE);
                        btnSendWish.setVisibility(View.VISIBLE);
                    } else {
                        tvBirthdayStatus.setVisibility(View.GONE);
                        btnSendWish.setVisibility(View.GONE);
                    }
                } else {
                    Toast.makeText(FriendDetailsActivity.this, "Friend not found", Toast.LENGTH_SHORT).show();
                    finish();
                }
            });
        }).start();
    }
    
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_friend_details, menu);
        return true;
    }
    
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        
        if (id == R.id.action_edit) {
            Intent intent = new Intent(this, EditFriendActivity.class);
            intent.putExtra("friend_id", friendId);
            startActivity(intent);
            return true;
        } else if (id == R.id.action_delete) {
            showDeleteDialog();
            return true;
        }
        
        return super.onOptionsItemSelected(item);
    }
    
    private void showDeleteDialog() {
        new AlertDialog.Builder(this)
                .setTitle("Delete Friend")
                .setMessage("Are you sure you want to delete " + friend.getName() + "?")
                .setPositiveButton("Delete", (dialog, which) -> {
                    new Thread(() -> {
                        databaseHelper.deleteFriend(friendId);
                        runOnUiThread(() -> {
                            Toast.makeText(FriendDetailsActivity.this, "Friend deleted", Toast.LENGTH_SHORT).show();
                            finish();
                        });
                    }).start();
                })
                .setNegativeButton("Cancel", null)
                .show();
    }
    
    @Override
    protected void onResume() {
        super.onResume();
        loadFriendData();
    }
    
    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
}
