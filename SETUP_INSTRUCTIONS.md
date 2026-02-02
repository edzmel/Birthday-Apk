# Buddy Application - Complete Setup Instructions

## Table of Contents
1. [Prerequisites](#prerequisites)
2. [Initial Setup](#initial-setup)
3. [Adding Drawable Resources](#adding-drawable-resources)
4. [Building the Project](#building-the-project)
5. [Running the Application](#running-the-application)
6. [Testing Guide](#testing-guide)
7. [Troubleshooting](#troubleshooting)

## Prerequisites

### Software Requirements
- **Android Studio**: Electric Eel (2022.1.1) or newer
- **JDK**: Version 8 or higher (JDK 11 recommended)
- **Android SDK**: 
  - Minimum SDK: API 24 (Android 7.0)
  - Target SDK: API 34 (Android 14)
  - Compile SDK: API 34

### Hardware Requirements
- Minimum 8GB RAM (16GB recommended)
- 4GB free disk space
- Android device or emulator for testing

## Initial Setup

### Step 1: Open Project in Android Studio

1. Launch Android Studio
2. Click **File → Open**
3. Navigate to the `BuddyApplication` folder
4. Click **OK** to open the project

### Step 2: Gradle Sync

1. Android Studio will automatically start syncing Gradle
2. Wait for the sync to complete (this may take 5-10 minutes on first sync)
3. If sync fails, check the error message and resolve dependencies

### Step 3: Configure Android SDK

1. Go to **File → Project Structure → SDK Location**
2. Ensure Android SDK path is correctly set
3. If not set, download the Android SDK from SDK Manager

### Step 4: Install Required SDK Components

1. Go to **Tools → SDK Manager**
2. In the "SDK Platforms" tab, ensure these are installed:
   - Android 14.0 (API 34) - Target SDK
   - Android 7.0 (API 24) - Minimum SDK
3. In the "SDK Tools" tab, ensure these are installed:
   - Android SDK Build-Tools 34
   - Android SDK Platform-Tools
   - Android Emulator (if using emulator)

## Adding Drawable Resources

The project requires several drawable icons. Here's how to add them:

### Method 1: Using Vector Asset Studio (Recommended)

For each required icon:

1. Right-click on `app/src/main/res/drawable`
2. Select **New → Vector Asset**
3. Click on the **Clip Art** icon
4. Search for the icon name from the list below
5. Adjust the name, size, and color as specified
6. Click **Next** and **Finish**

#### Required Icons:

| Icon Name | Search Term | Color | Purpose |
|-----------|-------------|-------|---------|
| ic_buddy | account_circle | #2196F3 | App logo |
| ic_male | male | #42A5F5 | Male gender icon |
| ic_female | female | #EF5350 | Female gender icon |
| ic_birthday | cake | #FFC107 | Birthday indicator |
| ic_whatsapp | message | #25D366 | WhatsApp action |
| ic_delete | delete | #F44336 | Delete action |
| ic_add | add | #FFFFFF | Add friend FAB |
| ic_search | search | #FFFFFF | Search icon |
| ic_chart | bar_chart | #FFFFFF | Reports menu |
| ic_edit | edit | #FFFFFF | Edit friend |

### Method 2: Create App Launcher Icon

1. Right-click on `res` folder
2. Select **New → Image Asset**
3. Choose "Launcher Icons (Adaptive and Legacy)"
4. Select an icon from clipart or upload your own
5. Adjust foreground, background layers
6. Click **Next** and **Finish**

### Method 3: Create Birthday Background Drawable

1. Right-click on `app/src/main/res/drawable`
2. Select **New → Drawable Resource File**
3. Name it `birthday_background.xml`
4. Replace the contents with:

```xml
<?xml version="1.0" encoding="utf-8"?>
<shape xmlns:android="http://schemas.android.com/apk/res/android"
    android:shape="rectangle">
    <solid android:color="#FFF8E1"/>
    <corners android:radius="8dp"/>
    <stroke
        android:width="2dp"
        android:color="@color/birthday"/>
</shape>
```

## Building the Project

### Step 1: Clean Project
```
Build → Clean Project
```
Wait for the process to complete.

### Step 2: Rebuild Project
```
Build → Rebuild Project
```
This will compile all source files and resources.

### Step 3: Resolve Any Errors

If you encounter errors:

1. **Missing imports**: Android Studio should auto-fix with Alt+Enter
2. **Resource not found**: Ensure all drawables are created
3. **Gradle sync issues**: Click "Sync Now" banner or File → Sync Project with Gradle Files

## Running the Application

### Option 1: Using Android Emulator

1. Click **Tools → Device Manager**
2. Click **Create Device**
3. Select a device (e.g., Pixel 5)
4. Select a system image (API 24 or higher)
5. Click **Next** and **Finish**
6. Start the emulator
7. Click the **Run** button (green play icon) or press **Shift+F10**
8. Select your emulator from the device list

### Option 2: Using Physical Device

1. Enable Developer Options on your Android device:
   - Go to Settings → About Phone
   - Tap "Build Number" 7 times
2. Enable USB Debugging:
   - Settings → Developer Options → USB Debugging
3. Connect device via USB
4. When prompted, allow USB debugging on your device
5. Click the **Run** button or press **Shift+F10**
6. Select your device from the device list

## Testing Guide

### Test Case 1: User Registration

1. Launch the app
2. Click "Register" on login screen
3. Fill in:
   - Username: testuser
   - Email: test@example.com
   - Password: password123
   - Confirm Password: password123
4. Click "Register"
5. **Expected**: Success message, navigate back to login

### Test Case 2: User Login

1. On login screen, enter:
   - Username: testuser
   - Password: password123
2. Click "Login"
3. **Expected**: Navigate to main friends list screen

### Test Case 3: Add Friend

1. Click the **+** floating action button
2. Fill in friend details:
   - Name: John Doe
   - Gender: Male
   - Date of Birth: Select from date picker
   - Phone: +60123456789
   - Email: john@example.com (optional)
3. Click "Save Friend"
4. **Expected**: Friend added, navigate back to list showing new friend

### Test Case 4: Search Friend

1. On main screen, click the search icon (magnifying glass)
2. Type part of a friend's name
3. **Expected**: List filters to show matching friends only

### Test Case 5: View Friend Details

1. Click on any friend from the list
2. **Expected**: Navigate to detail screen showing all friend information

### Test Case 6: Edit Friend

1. From friend details screen, click edit icon (pencil)
2. Modify some details
3. Click "Update Friend"
4. **Expected**: Friend updated, changes reflected in list

### Test Case 7: Delete Friend

1. From main screen, click delete icon on a friend card
   OR
   From friend details, click delete icon in toolbar
2. Confirm deletion in dialog
3. **Expected**: Friend removed from list

### Test Case 8: Birthday Notification

1. Add a friend with today's date of birth (use current month and day)
2. Close and reopen the app
3. **Expected**: Birthday reminder dialog appears

### Test Case 9: Send WhatsApp Birthday Wish

1. Add a friend with today's birthday
2. Click the WhatsApp icon next to their name
3. **Expected**: WhatsApp opens with pre-filled birthday message

**Note**: Requires WhatsApp installed on device

### Test Case 10: View Reports

1. Add several friends with different genders and birth months
2. Click menu (3 dots) → Reports
3. **Expected**: 
   - Pie chart showing gender distribution
   - Bar chart showing birthday distribution by month

### Test Case 11: Logout

1. Click menu (3 dots) → Logout
2. Confirm logout
3. **Expected**: Navigate to login screen, session cleared

## Troubleshooting

### Build Errors

#### Error: "Unresolved reference: R"
**Solution**: 
```
Build → Clean Project
Build → Rebuild Project
```

#### Error: "Cannot resolve symbol 'MaterialComponents'"
**Solution**:
1. Check internet connection
2. File → Invalidate Caches / Restart
3. File → Sync Project with Gradle Files

#### Error: "Manifest merger failed"
**Solution**:
1. Check AndroidManifest.xml for duplicate entries
2. Build → Clean Project

### Runtime Errors

#### App Crashes on Launch
**Solution**:
1. Check Logcat for error messages
2. Verify all Activities are declared in AndroidManifest.xml
3. Ensure database helper is initialized correctly

#### Birthday Dialog Not Appearing
**Solution**:
1. Verify friend's date of birth is set to today's date
2. Check database contains friends with birthdays
3. Add Log statements to debug birthday check logic

#### WhatsApp Not Opening
**Solution**:
1. Ensure WhatsApp is installed
2. Check phone number format (should include country code)
3. Verify permission in AndroidManifest.xml

### Database Issues

#### Friends Not Saving
**Solution**:
1. Check Logcat for SQLite errors
2. Verify DatabaseHelper is singleton
3. Clear app data: Settings → Apps → Buddy Application → Clear Data

#### Friends List Empty After Adding
**Solution**:
1. Verify user_id is correctly saved in session
2. Check database query filters
3. Add Log statements to track friend insertion

### UI Issues

#### Icons Not Displaying
**Solution**:
1. Verify all drawable files are created
2. Check file names match resource references
3. Build → Clean Project → Rebuild Project

#### Charts Not Rendering
**Solution**:
1. Verify MPAndroidChart dependency is synced
2. Ensure data is being loaded correctly
3. Check that there is data to display

## Performance Tips

1. **Use ProGuard** for release builds to reduce APK size
2. **Enable R8** for code optimization
3. **Test on multiple devices** to ensure compatibility
4. **Monitor memory usage** with Android Profiler

## Additional Resources

- [Android Developer Documentation](https://developer.android.com/)
- [Material Design Guidelines](https://material.io/design)
- [MPAndroidChart Wiki](https://github.com/PhilJay/MPAndroidChart/wiki)
- [SQLite Android Guide](https://developer.android.com/training/data-storage/sqlite)

## Getting Help

If you encounter issues not covered here:

1. Check the error message in Logcat
2. Search for the error on Stack Overflow
3. Review the code comments for implementation details
4. Consult Android Studio's built-in help

## Next Steps

After successful setup:

1. Test all features thoroughly
2. Add more friends to see full functionality
3. Customize the app (colors, themes, features)
4. Consider adding new features like:
   - Photo storage for friends
   - Social media integration
   - Cloud backup
   - Export/import contacts

---

**Version**: 1.0.0  
**Last Updated**: January 2026  
**Support**: For educational purposes
