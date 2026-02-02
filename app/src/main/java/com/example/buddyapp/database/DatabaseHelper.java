package com.example.buddyapp.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;

import com.example.buddyapp.models.Friend;
import com.example.buddyapp.models.User;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class DatabaseHelper extends SQLiteOpenHelper {
    private static final String TAG = "DatabaseHelper";
    
    // Database Info
    private static final String DATABASE_NAME = "buddyApp.db";
    private static final int DATABASE_VERSION = 1;
    
    // Table Names
    private static final String TABLE_USERS = "users";
    private static final String TABLE_FRIENDS = "friends";
    private static final String TABLE_BIRTHDAY_WISHES = "birthday_wishes";
    
    // Common Columns
    private static final String KEY_ID = "id";
    private static final String KEY_CREATED_AT = "created_at";
    
    // Users Table Columns
    private static final String KEY_USERNAME = "username";
    private static final String KEY_PASSWORD = "password";
    private static final String KEY_EMAIL = "email";
    
    // Friends Table Columns
    private static final String KEY_USER_ID = "user_id";
    private static final String KEY_NAME = "name";
    private static final String KEY_GENDER = "gender";
    private static final String KEY_DOB = "date_of_birth";
    private static final String KEY_PHONE = "phone";
    private static final String KEY_FRIEND_EMAIL = "email";
    
    // Birthday Wishes Table Columns
    private static final String KEY_FRIEND_ID = "friend_id";
    private static final String KEY_SENT_DATE = "sent_date";
    private static final String KEY_WISH_TYPE = "wish_type";
    
    private static DatabaseHelper instance;
    
    public static synchronized DatabaseHelper getInstance(Context context) {
        if (instance == null) {
            instance = new DatabaseHelper(context.getApplicationContext());
        }
        return instance;
    }
    
    private DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }
    
    @Override
    public void onCreate(SQLiteDatabase db) {
        // Create Users Table
        String CREATE_USERS_TABLE = "CREATE TABLE " + TABLE_USERS + "("
                + KEY_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + KEY_USERNAME + " TEXT UNIQUE NOT NULL,"
                + KEY_PASSWORD + " TEXT NOT NULL,"
                + KEY_EMAIL + " TEXT,"
                + KEY_CREATED_AT + " TEXT"
                + ")";
        
        // Create Friends Table
        String CREATE_FRIENDS_TABLE = "CREATE TABLE " + TABLE_FRIENDS + "("
                + KEY_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + KEY_USER_ID + " INTEGER NOT NULL,"
                + KEY_NAME + " TEXT NOT NULL,"
                + KEY_GENDER + " TEXT,"
                + KEY_DOB + " TEXT,"
                + KEY_PHONE + " TEXT,"
                + KEY_FRIEND_EMAIL + " TEXT,"
                + KEY_CREATED_AT + " TEXT,"
                + "FOREIGN KEY(" + KEY_USER_ID + ") REFERENCES " + TABLE_USERS + "(" + KEY_ID + ")"
                + ")";
        
        // Create Birthday Wishes Table
        String CREATE_WISHES_TABLE = "CREATE TABLE " + TABLE_BIRTHDAY_WISHES + "("
                + KEY_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + KEY_FRIEND_ID + " INTEGER NOT NULL,"
                + KEY_SENT_DATE + " TEXT,"
                + KEY_WISH_TYPE + " TEXT,"
                + "FOREIGN KEY(" + KEY_FRIEND_ID + ") REFERENCES " + TABLE_FRIENDS + "(" + KEY_ID + ")"
                + ")";
        
        db.execSQL(CREATE_USERS_TABLE);
        db.execSQL(CREATE_FRIENDS_TABLE);
        db.execSQL(CREATE_WISHES_TABLE);
        
        Log.d(TAG, "Database tables created successfully");
    }
    
    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        if (oldVersion != newVersion) {
            db.execSQL("DROP TABLE IF EXISTS " + TABLE_BIRTHDAY_WISHES);
            db.execSQL("DROP TABLE IF EXISTS " + TABLE_FRIENDS);
            db.execSQL("DROP TABLE IF EXISTS " + TABLE_USERS);
            onCreate(db);
        }
    }
    
    // USER OPERATIONS
    
    public long addUser(User user) {
        SQLiteDatabase db = this.getWritableDatabase();
        long userId = -1;
        
        try {
            ContentValues values = new ContentValues();
            values.put(KEY_USERNAME, user.getUsername());
            values.put(KEY_PASSWORD, user.getPassword());
            values.put(KEY_EMAIL, user.getEmail());
            values.put(KEY_CREATED_AT, getCurrentDateTime());
            
            userId = db.insert(TABLE_USERS, null, values);
            Log.d(TAG, "User added with ID: " + userId);
        } catch (Exception e) {
            Log.e(TAG, "Error adding user", e);
        } finally {
            db.close();
        }
        
        return userId;
    }
    
    public User getUser(String username, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        User user = null;
        
        String query = "SELECT * FROM " + TABLE_USERS + " WHERE " + KEY_USERNAME + " = ? AND " + KEY_PASSWORD + " = ?";
        Cursor cursor = db.rawQuery(query, new String[]{username, password});
        
        try {
            if (cursor.moveToFirst()) {
                user = new User();
                user.setId(cursor.getInt(cursor.getColumnIndexOrThrow(KEY_ID)));
                user.setUsername(cursor.getString(cursor.getColumnIndexOrThrow(KEY_USERNAME)));
                user.setPassword(cursor.getString(cursor.getColumnIndexOrThrow(KEY_PASSWORD)));
                user.setEmail(cursor.getString(cursor.getColumnIndexOrThrow(KEY_EMAIL)));
            }
        } catch (Exception e) {
            Log.e(TAG, "Error getting user", e);
        } finally {
            cursor.close();
            db.close();
        }
        
        return user;
    }
    
    public boolean isUsernameExists(String username) {
        SQLiteDatabase db = this.getReadableDatabase();
        String query = "SELECT 1 FROM " + TABLE_USERS + " WHERE " + KEY_USERNAME + " = ?";
        Cursor cursor = db.rawQuery(query, new String[]{username});
        boolean exists = cursor.getCount() > 0;
        cursor.close();
        db.close();
        return exists;
    }
    
    // FRIEND OPERATIONS (CRUDS)
    
    public long addFriend(Friend friend) {
        SQLiteDatabase db = this.getWritableDatabase();
        long friendId = -1;
        
        try {
            ContentValues values = new ContentValues();
            values.put(KEY_USER_ID, friend.getUserId());
            values.put(KEY_NAME, friend.getName());
            values.put(KEY_GENDER, friend.getGender());
            values.put(KEY_DOB, friend.getDateOfBirth());
            values.put(KEY_PHONE, friend.getPhone());
            values.put(KEY_FRIEND_EMAIL, friend.getEmail());
            values.put(KEY_CREATED_AT, getCurrentDateTime());
            
            friendId = db.insert(TABLE_FRIENDS, null, values);
            Log.d(TAG, "Friend added with ID: " + friendId);
        } catch (Exception e) {
            Log.e(TAG, "Error adding friend", e);
        } finally {
            db.close();
        }
        
        return friendId;
    }
    
    public List<Friend> getAllFriends(int userId) {
        List<Friend> friendList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        
        String query = "SELECT * FROM " + TABLE_FRIENDS + " WHERE " + KEY_USER_ID + " = ? ORDER BY " + KEY_NAME + " ASC";
        Cursor cursor = db.rawQuery(query, new String[]{String.valueOf(userId)});
        
        try {
            if (cursor.moveToFirst()) {
                do {
                    Friend friend = new Friend();
                    friend.setId(cursor.getInt(cursor.getColumnIndexOrThrow(KEY_ID)));
                    friend.setUserId(cursor.getInt(cursor.getColumnIndexOrThrow(KEY_USER_ID)));
                    friend.setName(cursor.getString(cursor.getColumnIndexOrThrow(KEY_NAME)));
                    friend.setGender(cursor.getString(cursor.getColumnIndexOrThrow(KEY_GENDER)));
                    friend.setDateOfBirth(cursor.getString(cursor.getColumnIndexOrThrow(KEY_DOB)));
                    friend.setPhone(cursor.getString(cursor.getColumnIndexOrThrow(KEY_PHONE)));
                    friend.setEmail(cursor.getString(cursor.getColumnIndexOrThrow(KEY_FRIEND_EMAIL)));
                    friendList.add(friend);
                } while (cursor.moveToNext());
            }
        } catch (Exception e) {
            Log.e(TAG, "Error getting friends", e);
        } finally {
            cursor.close();
            db.close();
        }
        
        return friendList;
    }
    
    public Friend getFriend(int friendId) {
        SQLiteDatabase db = this.getReadableDatabase();
        Friend friend = null;
        
        String query = "SELECT * FROM " + TABLE_FRIENDS + " WHERE " + KEY_ID + " = ?";
        Cursor cursor = db.rawQuery(query, new String[]{String.valueOf(friendId)});
        
        try {
            if (cursor.moveToFirst()) {
                friend = new Friend();
                friend.setId(cursor.getInt(cursor.getColumnIndexOrThrow(KEY_ID)));
                friend.setUserId(cursor.getInt(cursor.getColumnIndexOrThrow(KEY_USER_ID)));
                friend.setName(cursor.getString(cursor.getColumnIndexOrThrow(KEY_NAME)));
                friend.setGender(cursor.getString(cursor.getColumnIndexOrThrow(KEY_GENDER)));
                friend.setDateOfBirth(cursor.getString(cursor.getColumnIndexOrThrow(KEY_DOB)));
                friend.setPhone(cursor.getString(cursor.getColumnIndexOrThrow(KEY_PHONE)));
                friend.setEmail(cursor.getString(cursor.getColumnIndexOrThrow(KEY_FRIEND_EMAIL)));
            }
        } catch (Exception e) {
            Log.e(TAG, "Error getting friend", e);
        } finally {
            cursor.close();
            db.close();
        }
        
        return friend;
    }
    
    public int updateFriend(Friend friend) {
        SQLiteDatabase db = this.getWritableDatabase();
        int rowsAffected = 0;
        
        try {
            ContentValues values = new ContentValues();
            values.put(KEY_NAME, friend.getName());
            values.put(KEY_GENDER, friend.getGender());
            values.put(KEY_DOB, friend.getDateOfBirth());
            values.put(KEY_PHONE, friend.getPhone());
            values.put(KEY_FRIEND_EMAIL, friend.getEmail());
            
            rowsAffected = db.update(TABLE_FRIENDS, values, KEY_ID + " = ?",
                    new String[]{String.valueOf(friend.getId())});
            Log.d(TAG, "Friend updated: " + rowsAffected + " rows affected");
        } catch (Exception e) {
            Log.e(TAG, "Error updating friend", e);
        } finally {
            db.close();
        }
        
        return rowsAffected;
    }
    
    public void deleteFriend(int friendId) {
        SQLiteDatabase db = this.getWritableDatabase();
        
        try {
            // Delete associated birthday wishes first
            db.delete(TABLE_BIRTHDAY_WISHES, KEY_FRIEND_ID + " = ?",
                    new String[]{String.valueOf(friendId)});
            
            // Delete friend
            db.delete(TABLE_FRIENDS, KEY_ID + " = ?",
                    new String[]{String.valueOf(friendId)});
            Log.d(TAG, "Friend deleted with ID: " + friendId);
        } catch (Exception e) {
            Log.e(TAG, "Error deleting friend", e);
        } finally {
            db.close();
        }
    }
    
    public List<Friend> searchFriends(int userId, String searchQuery) {
        List<Friend> friendList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        
        String query = "SELECT * FROM " + TABLE_FRIENDS + 
                " WHERE " + KEY_USER_ID + " = ? AND (" +
                KEY_NAME + " LIKE ? OR " +
                KEY_PHONE + " LIKE ? OR " +
                KEY_FRIEND_EMAIL + " LIKE ?)" +
                " ORDER BY " + KEY_NAME + " ASC";
        
        String searchPattern = "%" + searchQuery + "%";
        Cursor cursor = db.rawQuery(query, new String[]{
                String.valueOf(userId), searchPattern, searchPattern, searchPattern
        });
        
        try {
            if (cursor.moveToFirst()) {
                do {
                    Friend friend = new Friend();
                    friend.setId(cursor.getInt(cursor.getColumnIndexOrThrow(KEY_ID)));
                    friend.setUserId(cursor.getInt(cursor.getColumnIndexOrThrow(KEY_USER_ID)));
                    friend.setName(cursor.getString(cursor.getColumnIndexOrThrow(KEY_NAME)));
                    friend.setGender(cursor.getString(cursor.getColumnIndexOrThrow(KEY_GENDER)));
                    friend.setDateOfBirth(cursor.getString(cursor.getColumnIndexOrThrow(KEY_DOB)));
                    friend.setPhone(cursor.getString(cursor.getColumnIndexOrThrow(KEY_PHONE)));
                    friend.setEmail(cursor.getString(cursor.getColumnIndexOrThrow(KEY_FRIEND_EMAIL)));
                    friendList.add(friend);
                } while (cursor.moveToNext());
            }
        } catch (Exception e) {
            Log.e(TAG, "Error searching friends", e);
        } finally {
            cursor.close();
            db.close();
        }
        
        return friendList;
    }
    
    // BIRTHDAY WISH OPERATIONS
    
    public long addBirthdayWish(int friendId, String wishType) {
        SQLiteDatabase db = this.getWritableDatabase();
        long wishId = -1;
        
        try {
            ContentValues values = new ContentValues();
            values.put(KEY_FRIEND_ID, friendId);
            values.put(KEY_SENT_DATE, getCurrentDateTime());
            values.put(KEY_WISH_TYPE, wishType);
            
            wishId = db.insert(TABLE_BIRTHDAY_WISHES, null, values);
            Log.d(TAG, "Birthday wish recorded with ID: " + wishId);
        } catch (Exception e) {
            Log.e(TAG, "Error recording birthday wish", e);
        } finally {
            db.close();
        }
        
        return wishId;
    }
    
    // REPORT OPERATIONS
    
    public int getMaleCount(int userId) {
        return getGenderCount(userId, "Male");
    }
    
    public int getFemaleCount(int userId) {
        return getGenderCount(userId, "Female");
    }
    
    private int getGenderCount(int userId, String gender) {
        SQLiteDatabase db = this.getReadableDatabase();
        int count = 0;
        
        String query = "SELECT COUNT(*) FROM " + TABLE_FRIENDS + 
                " WHERE " + KEY_USER_ID + " = ? AND " + KEY_GENDER + " = ?";
        Cursor cursor = db.rawQuery(query, new String[]{String.valueOf(userId), gender});
        
        try {
            if (cursor.moveToFirst()) {
                count = cursor.getInt(0);
            }
        } catch (Exception e) {
            Log.e(TAG, "Error getting gender count", e);
        } finally {
            cursor.close();
            db.close();
        }
        
        return count;
    }
    
    public int[] getBirthdayCountsByMonth(int userId) {
        int[] monthlyCounts = new int[12];
        SQLiteDatabase db = this.getReadableDatabase();
        
        String query = "SELECT " + KEY_DOB + " FROM " + TABLE_FRIENDS + 
                " WHERE " + KEY_USER_ID + " = ?";
        Cursor cursor = db.rawQuery(query, new String[]{String.valueOf(userId)});
        
        try {
            if (cursor.moveToFirst()) {
                do {
                    String dob = cursor.getString(0);
                    if (dob != null && !dob.isEmpty()) {
                        String[] parts = dob.split("-");
                        if (parts.length >= 2) {
                            int month = Integer.parseInt(parts[1]) - 1; // 0-indexed
                            if (month >= 0 && month < 12) {
                                monthlyCounts[month]++;
                            }
                        }
                    }
                } while (cursor.moveToNext());
            }
        } catch (Exception e) {
            Log.e(TAG, "Error getting birthday counts", e);
        } finally {
            cursor.close();
            db.close();
        }
        
        return monthlyCounts;
    }
    
    public List<Friend> getTodaysBirthdays(int userId) {
        List<Friend> birthdayFriends = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        
        // Get today's month and day
        SimpleDateFormat sdf = new SimpleDateFormat("MM-dd", Locale.getDefault());
        String today = sdf.format(new Date());
        
        String query = "SELECT * FROM " + TABLE_FRIENDS + 
                " WHERE " + KEY_USER_ID + " = ? AND substr(" + KEY_DOB + ", 6, 5) = ?";
        Cursor cursor = db.rawQuery(query, new String[]{String.valueOf(userId), today});
        
        try {
            if (cursor.moveToFirst()) {
                do {
                    Friend friend = new Friend();
                    friend.setId(cursor.getInt(cursor.getColumnIndexOrThrow(KEY_ID)));
                    friend.setUserId(cursor.getInt(cursor.getColumnIndexOrThrow(KEY_USER_ID)));
                    friend.setName(cursor.getString(cursor.getColumnIndexOrThrow(KEY_NAME)));
                    friend.setGender(cursor.getString(cursor.getColumnIndexOrThrow(KEY_GENDER)));
                    friend.setDateOfBirth(cursor.getString(cursor.getColumnIndexOrThrow(KEY_DOB)));
                    friend.setPhone(cursor.getString(cursor.getColumnIndexOrThrow(KEY_PHONE)));
                    friend.setEmail(cursor.getString(cursor.getColumnIndexOrThrow(KEY_FRIEND_EMAIL)));
                    birthdayFriends.add(friend);
                } while (cursor.moveToNext());
            }
        } catch (Exception e) {
            Log.e(TAG, "Error getting today's birthdays", e);
        } finally {
            cursor.close();
            db.close();
        }
        
        return birthdayFriends;
    }
    
    private String getCurrentDateTime() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());
        return sdf.format(new Date());
    }
}
