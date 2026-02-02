package com.example.buddyapp.activities;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.appcompat.widget.SearchView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.buddyapp.R;
import com.example.buddyapp.adapters.FriendAdapter;
import com.example.buddyapp.database.DatabaseHelper;
import com.example.buddyapp.models.Friend;
import com.example.buddyapp.utils.SessionManager;
import com.example.buddyapp.utils.WhatsAppHelper;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    
    private RecyclerView recyclerView;
    private FloatingActionButton fabAdd;
    private ProgressBar progressBar;
    private TextView tvEmpty;
    
    private FriendAdapter friendAdapter;
    private List<Friend> friendList;
    private DatabaseHelper databaseHelper;
    private SessionManager sessionManager;
    private int userId;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        
        sessionManager = new SessionManager(this);
        databaseHelper = DatabaseHelper.getInstance(this);
        userId = sessionManager.getUserId();
        
        initViews();
        setupRecyclerView();
        loadFriends();
        
        fabAdd.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, AddFriendActivity.class));
        });
        
        // Check for today's birthdays
        checkTodaysBirthdays();
    }
    
    private void initViews() {
        androidx.appcompat.widget.Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        
        recyclerView = findViewById(R.id.recyclerView);
        fabAdd = findViewById(R.id.fabAdd);
        progressBar = findViewById(R.id.progressBar);
        tvEmpty = findViewById(R.id.tvEmpty);
    }
    
    private void setupRecyclerView() {
        friendList = new ArrayList<>();
        friendAdapter = new FriendAdapter(this, friendList);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(friendAdapter);
        
        friendAdapter.setOnItemClickListener(new FriendAdapter.OnItemClickListener() {
            @Override
            public void onItemClick(Friend friend) {
                Intent intent = new Intent(MainActivity.this, FriendDetailsActivity.class);
                intent.putExtra("friend_id", friend.getId());
                startActivity(intent);
            }
            
            @Override
            public void onWhatsAppClick(Friend friend) {
                WhatsAppHelper.sendBirthdayWish(MainActivity.this, friend.getPhone(), friend.getName());
                databaseHelper.addBirthdayWish(friend.getId(), "manual");
                Toast.makeText(MainActivity.this, "Opening WhatsApp...", Toast.LENGTH_SHORT).show();
            }
            
            @Override
            public void onDeleteClick(Friend friend) {
                showDeleteDialog(friend);
            }
        });
    }
    
    private void loadFriends() {
        progressBar.setVisibility(View.VISIBLE);
        
        new Thread(() -> {
            try {
                List<Friend> friends = databaseHelper.getAllFriends(userId);
                
                runOnUiThread(() -> {
                    if (isFinishing() || isDestroyed()) return;

                    progressBar.setVisibility(View.GONE);
                    friendAdapter.updateList(friends);
                    
                    if (friendList.isEmpty()) {
                        tvEmpty.setVisibility(View.VISIBLE);
                        recyclerView.setVisibility(View.GONE);
                    } else {
                        tvEmpty.setVisibility(View.GONE);
                        recyclerView.setVisibility(View.VISIBLE);
                    }
                });
            } catch (Exception e) {
                e.printStackTrace();
                runOnUiThread(() -> {
                    if (isFinishing() || isDestroyed()) return;
                    progressBar.setVisibility(View.GONE);
                    Toast.makeText(MainActivity.this, "Error loading friends: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                });
            }
        }).start();
    }
    
    private void showDeleteDialog(Friend friend) {
        new AlertDialog.Builder(this)
                .setTitle("Delete Friend")
                .setMessage("Are you sure you want to delete " + friend.getName() + "?")
                .setPositiveButton("Delete", (dialog, which) -> {
                    new Thread(() -> {
                        databaseHelper.deleteFriend(friend.getId());
                        runOnUiThread(() -> {
                            Toast.makeText(MainActivity.this, "Friend deleted", Toast.LENGTH_SHORT).show();
                            loadFriends();
                        });
                    }).start();
                })
                .setNegativeButton("Cancel", null)
                .show();
    }
    
    private void checkTodaysBirthdays() {
        new Thread(() -> {
            try {
                List<Friend> birthdayFriends = databaseHelper.getTodaysBirthdays(userId);
                
                if (!birthdayFriends.isEmpty()) {
                    runOnUiThread(() -> {
                        if (isFinishing() || isDestroyed()) return;

                        StringBuilder message = new StringBuilder("Today's Birthdays:\n\n");
                        for (Friend friend : birthdayFriends) {
                            message.append("🎉 ").append(friend.getName()).append("\n");
                        }
                        message.append("\nWould you like to send wishes?");
                        
                        new AlertDialog.Builder(this)
                                .setTitle("Birthday Reminder")
                                .setMessage(message.toString())
                                .setPositiveButton("Send Wishes", (dialog, which) -> {
                                    // User can manually send wishes from the list
                                    Toast.makeText(MainActivity.this, 
                                            "Click WhatsApp icon next to friend's name", 
                                            Toast.LENGTH_LONG).show();
                                })
                                .setNegativeButton("Later", null)
                                .show();
                    });
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }).start();
    }
    
    @Override
    protected void onResume() {
        super.onResume();
        loadFriends();
    }
    
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        
        MenuItem searchItem = menu.findItem(R.id.action_search);
        SearchView searchView = (SearchView) searchItem.getActionView();
        if (searchView != null) {
            searchView.setQueryHint("Search friends...");
            
            searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
                @Override
                public boolean onQueryTextSubmit(String query) {
                    return false;
                }
                
                @Override
                public boolean onQueryTextChange(String newText) {
                    friendAdapter.filter(newText);
                    return true;
                }
            });
        }
        
        return true;
    }
    
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        
        if (id == R.id.action_reports) {
            startActivity(new Intent(MainActivity.this, ReportsActivity.class));
            return true;
        } else if (id == R.id.action_logout) {
            showLogoutDialog();
            return true;
        } else if (id == R.id.action_toggle_dark_mode) {
            toggleDarkMode();
            return true;
        }
        
        return super.onOptionsItemSelected(item);
    }
    
    private void toggleDarkMode() {
        int currentNightMode = getResources().getConfiguration().uiMode & android.content.res.Configuration.UI_MODE_NIGHT_MASK;
        if (currentNightMode == android.content.res.Configuration.UI_MODE_NIGHT_YES) {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
        } else {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES);
        }
        recreate();
    }
    
    private void showLogoutDialog() {
        new AlertDialog.Builder(this)
                .setTitle("Logout")
                .setMessage("Are you sure you want to logout?")
                .setPositiveButton("Logout", (dialog, which) -> {
                    sessionManager.logout();
                    Intent intent = new Intent(MainActivity.this, LoginActivity.class);
                    intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                    startActivity(intent);
                    finish();
                })
                .setNegativeButton("Cancel", null)
                .show();
    }
}
