# Drawable Resources Guide

Since we cannot create actual image files programmatically, you'll need to add these drawable resources manually in Android Studio. Here are all the required drawables and how to create them:

## Method 1: Using Android Studio's Vector Asset Studio (Recommended)

1. Right-click on `res/drawable` folder
2. Select New → Vector Asset
3. Choose "Clip Art" and search for the icon name
4. Click "Next" and "Finish"

## Required Drawables

### Icons Needed:

1. **ic_buddy.xml** (App Logo)
   - Use Vector Asset Studio
   - Search for: "person" or "account_circle"
   - Color: @color/colorPrimary
   - Size: 24dp

2. **ic_male.xml**
   - Search for: "male" or "person"
   - Color: #42A5F5 (Blue)
   - Size: 24dp

3. **ic_female.xml**
   - Search for: "female" or "person"
   - Color: #EF5350 (Red)
   - Size: 24dp

4. **ic_birthday.xml**
   - Search for: "cake" or "celebration"
   - Color: #FFC107 (Amber/Birthday color)
   - Size: 24dp

5. **ic_whatsapp.xml**
   - Search for: "message" or "chat"
   - Color: #25D366 (WhatsApp green)
   - Size: 24dp
   - Alternative: Download WhatsApp icon from official brand resources

6. **ic_delete.xml**
   - Search for: "delete" or "delete_outline"
   - Color: #F44336 (Red)
   - Size: 24dp

7. **ic_add.xml**
   - Search for: "add"
   - Color: @color/white
   - Size: 24dp

8. **ic_search.xml**
   - Search for: "search"
   - Color: @color/white
   - Size: 24dp

9. **ic_chart.xml**
   - Search for: "bar_chart" or "pie_chart"
   - Color: @color/white
   - Size: 24dp

10. **ic_edit.xml**
    - Search for: "edit" or "edit_outline"
    - Color: @color/white
    - Size: 24dp

## Method 2: Create XML Vector Drawables Manually

Here are some sample XML vector drawables you can create:

### ic_add.xml
```xml
<vector xmlns:android="http://schemas.android.com/apk/res/android"
    android:width="24dp"
    android:height="24dp"
    android:viewportWidth="24"
    android:viewportHeight="24"
    android:tint="?attr/colorControlNormal">
    <path
        android:fillColor="@android:color/white"
        android:pathData="M19,13h-6v6h-2v-6H5v-2h6V5h2v6h6v2z"/>
</vector>
```

### ic_delete.xml
```xml
<vector xmlns:android="http://schemas.android.com/apk/res/android"
    android:width="24dp"
    android:height="24dp"
    android:viewportWidth="24"
    android:viewportHeight="24"
    android:tint="#F44336">
    <path
        android:fillColor="@android:color/white"
        android:pathData="M6,19c0,1.1 0.9,2 2,2h8c1.1,0 2,-0.9 2,-2V7H6v12zM19,4h-3.5l-1,-1h-5l-1,1H5v2h14V4z"/>
</vector>
```

### ic_search.xml
```xml
<vector xmlns:android="http://schemas.android.com/apk/res/android"
    android:width="24dp"
    android:height="24dp"
    android:viewportWidth="24"
    android:viewportHeight="24"
    android:tint="?attr/colorControlNormal">
    <path
        android:fillColor="@android:color/white"
        android:pathData="M15.5,14h-0.79l-0.28,-0.27C15.41,12.59 16,11.11 16,9.5 16,5.91 13.09,3 9.5,3S3,5.91 3,9.5 5.91,16 9.5,16c1.61,0 3.09,-0.59 4.23,-1.57l0.27,0.28v0.79l5,4.99L20.49,19l-4.99,-5zM9.5,14C7.01,14 5,11.99 5,9.5S7.01,5 9.5,5 14,7.01 14,9.5 11.99,14 9.5,14z"/>
</vector>
```

### ic_edit.xml
```xml
<vector xmlns:android="http://schemas.android.com/apk/res/android"
    android:width="24dp"
    android:height="24dp"
    android:viewportWidth="24"
    android:viewportHeight="24"
    android:tint="?attr/colorControlNormal">
    <path
        android:fillColor="@android:color/white"
        android:pathData="M3,17.25V21h3.75L17.81,9.94l-3.75,-3.75L3,17.25zM20.71,7.04c0.39,-0.39 0.39,-1.02 0,-1.41l-2.34,-2.34c-0.39,-0.39 -1.02,-0.39 -1.41,0l-1.83,1.83 3.75,3.75 1.83,-1.83z"/>
</vector>
```

## Additional Drawable - birthday_background.xml

Create this shape drawable for the birthday banner:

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

## App Icons (mipmap folders)

For app launcher icons:
1. Right-click on `res` folder
2. New → Image Asset
3. Configure your app icon using the wizard
4. This will create all necessary mipmap densities

## Quick Setup in Android Studio

To add all these icons quickly:
1. Open Android Studio
2. Go to File → New → Vector Asset
3. For each icon listed above, create the vector asset
4. Or copy the XML code provided and paste into new XML files in the drawable folder

## Troubleshooting

If icons don't show:
- Make sure filenames are lowercase and use underscores (no spaces or hyphens)
- Verify files are in `app/src/main/res/drawable` folder
- Clean and rebuild project (Build → Clean Project → Rebuild Project)
- Invalidate caches and restart (File → Invalidate Caches / Restart)

## Note

You can also download free icon packs from:
- Material Design Icons: https://material.io/resources/icons/
- Icons8: https://icons8.com/
- Flaticon: https://www.flaticon.com/

Make sure to comply with the license requirements when using external icons.
