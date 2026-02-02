# Buddy Application - Android Project

## Project Overview
A complete Android mobile application for managing friend information with birthday tracking, WhatsApp integration, and graphical reports.

## Features Implemented
1. ✅ Store friend information (name, gender, DOB, phone, email)
2. ✅ Complete CRUDS operations (Create, Read, Update, Delete, Search)
3. ✅ Search for particular friends
4. ✅ Send birthday wishes via WhatsApp (manual/automatic)
5. ✅ Graphical reports:
   - Gender distribution (male/female friends)
   - Birthday distribution by month (Jan-Dec)
6. ✅ Login & Logout functionality
7. ✅ SQLite database with multiple tables
8. ✅ User authentication system

## Project Structure
```
BuddyApplication/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/example/buddyapp/
│   │   │   │   ├── activities/
│   │   │   │   │   ├── LoginActivity.java
│   │   │   │   │   ├── RegisterActivity.java
│   │   │   │   │   ├── MainActivity.java
│   │   │   │   │   ├── AddFriendActivity.java
│   │   │   │   │   ├── EditFriendActivity.java
│   │   │   │   │   ├── FriendDetailsActivity.java
│   │   │   │   │   └── ReportsActivity.java
│   │   │   │   ├── database/
│   │   │   │   │   ├── DatabaseHelper.java
│   │   │   │   │   └── DatabaseManager.java
│   │   │   │   ├── models/
│   │   │   │   │   ├── User.java
│   │   │   │   │   └── Friend.java
│   │   │   │   ├── adapters/
│   │   │   │   │   └── FriendAdapter.java
│   │   │   │   └── utils/
│   │   │   │       ├── SessionManager.java
│   │   │   │       └── WhatsAppHelper.java
│   │   │   ├── res/
│   │   │   │   ├── layout/
│   │   │   │   ├── drawable/
│   │   │   │   ├── values/
│   │   │   │   └── menu/
│   │   │   └── AndroidManifest.xml
│   │   └── build.gradle
│   └── build.gradle
└── build.gradle
```

## Setup Instructions

### Prerequisites
- Android Studio (Latest version recommended)
- JDK 8 or higher
- Android SDK (API Level 24 or higher)
- Minimum SDK: API 24 (Android 7.0)
- Target SDK: API 34 (Android 14)

### Installation Steps

1. **Open Android Studio**
   - Launch Android Studio
   - Select "Open an Existing Project"
   - Navigate to the BuddyApplication folder

2. **Sync Gradle**
   - Wait for Android Studio to sync Gradle files
   - If prompted, update Gradle plugin

3. **Configure Android SDK**
   - Go to File → Project Structure → SDK Location
   - Ensure Android SDK is properly configured

4. **Add Dependencies**
   - All dependencies are already configured in build.gradle
   - Key libraries used:
     - MPAndroidChart for graphs
     - Material Design Components
     - SQLite (built-in)

5. **Build the Project**
   - Build → Make Project (Ctrl+F9)
   - Fix any errors if they appear

6. **Run the Application**
   - Connect an Android device or start an emulator
   - Click Run button or press Shift+F10
   - Select your device/emulator

## Database Schema

### Table: users
- id (INTEGER PRIMARY KEY AUTOINCREMENT)
- username (TEXT UNIQUE)
- password (TEXT)
- email (TEXT)
- created_at (TEXT)

### Table: friends
- id (INTEGER PRIMARY KEY AUTOINCREMENT)
- user_id (INTEGER FOREIGN KEY)
- name (TEXT)
- gender (TEXT)
- date_of_birth (TEXT)
- phone (TEXT)
- email (TEXT)
- created_at (TEXT)

### Table: birthday_wishes
- id (INTEGER PRIMARY KEY AUTOINCREMENT)
- friend_id (INTEGER FOREIGN KEY)
- sent_date (TEXT)
- wish_type (TEXT) -- manual/automatic

## Features Usage

### 1. Login/Registration
- First-time users must register with username, email, and password
- Existing users can login with their credentials
- Session management keeps users logged in

### 2. Friend Management
- **Add Friend**: Click the '+' button on main screen
- **View Friend**: Tap on any friend in the list
- **Edit Friend**: Long press on friend or click edit in details
- **Delete Friend**: Swipe left on friend or click delete in details
- **Search Friend**: Use the search icon in toolbar

### 3. Birthday Wishes
- **Manual**: Click WhatsApp icon next to friend with birthday
- **Automatic**: App checks for birthdays and prompts automatically
- Requires WhatsApp installed on device

### 4. Reports
- Access from menu → Reports
- View gender distribution pie chart
- View monthly birthday distribution bar chart
- Interactive charts with data labels

## Permissions Required
```xml
<uses-permission android:name="android.permission.INTERNET" />
<uses-permission android:name="android.permission.READ_CONTACTS" />
```

## Testing

### Test Accounts
Create your own account through the registration screen.

### Sample Data
You can add test friends with various birthdates to test all features.

## Troubleshooting

### Common Issues

1. **Build Errors**
   - Clean Project: Build → Clean Project
   - Rebuild Project: Build → Rebuild Project
   - Invalidate Caches: File → Invalidate Caches / Restart

2. **WhatsApp Not Opening**
   - Ensure WhatsApp is installed
   - Check if phone number is in correct format
   - Grant necessary permissions

3. **Database Issues**
   - Clear app data: Settings → Apps → Buddy Application → Clear Data
   - Uninstall and reinstall the app

4. **Charts Not Displaying**
   - Ensure MPAndroidChart dependency is synced
   - Check if there's data in the database

## Technologies Used
- **Language**: Java
- **Database**: SQLite
- **UI**: Material Design Components
- **Charts**: MPAndroidChart library
- **Architecture**: MVC Pattern
- **Min SDK**: 24 (Android 7.0)
- **Target SDK**: 34 (Android 14)

## Future Enhancements
- Push notifications for birthdays
- Cloud backup/sync
- Social media integration
- Gift suggestions
- Event calendar integration
- Photo storage for friends
- Import contacts from phone

## Developer Notes
- All database operations are performed on background threads
- Session management using SharedPreferences
- Input validation on all forms
- Secure password storage (consider encryption for production)
- WhatsApp integration uses Intent with phone number

## License
Educational Project - Free to use and modify

## Support
For issues or questions, refer to the inline code comments or Android documentation.

---
**Version**: 1.0.0  
**Last Updated**: January 2026  
**Developed for**: Android Studio Project
