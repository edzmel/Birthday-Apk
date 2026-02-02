package com.example.buddyapp.models;

import java.io.Serializable;

public class Friend implements Serializable {
    private int id;
    private int userId;
    private String name;
    private String gender;
    private String dateOfBirth;
    private String phone;
    private String email;
    
    public Friend() {
    }
    
    public Friend(int userId, String name, String gender, String dateOfBirth, String phone, String email) {
        this.userId = userId;
        this.name = name;
        this.gender = gender;
        this.dateOfBirth = dateOfBirth;
        this.phone = phone;
        this.email = email;
    }
    
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public int getUserId() {
        return userId;
    }
    
    public void setUserId(int userId) {
        this.userId = userId;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getGender() {
        return gender;
    }
    
    public void setGender(String gender) {
        this.gender = gender;
    }
    
    public String getDateOfBirth() {
        return dateOfBirth;
    }
    
    public void setDateOfBirth(String dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }
    
    public String getPhone() {
        return phone;
    }
    
    public void setPhone(String phone) {
        this.phone = phone;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public boolean isBirthdayToday() {
        if (dateOfBirth == null || dateOfBirth.isEmpty()) {
            return false;
        }
        
        String[] parts = dateOfBirth.split("-");
        if (parts.length >= 3) {
            java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("MM-dd", java.util.Locale.getDefault());
            String today = sdf.format(new java.util.Date());
            String birthdayMonthDay = parts[1] + "-" + parts[2];
            return today.equals(birthdayMonthDay);
        }
        return false;
    }
}
