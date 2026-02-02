package com.example.buddyapp.utils;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.widget.Toast;

public class WhatsAppHelper {
    
    public static void sendBirthdayWish(Context context, String phoneNumber, String friendName) {
        if (!isWhatsAppInstalled(context)) {
            Toast.makeText(context, "WhatsApp is not installed", Toast.LENGTH_SHORT).show();
            return;
        }
        
        try {
            // Format phone number - remove any non-digit characters
            String formattedNumber = phoneNumber.replaceAll("[^0-9]", "");
            
            // Add country code if not present (assuming Malaysia +60)
            if (!formattedNumber.startsWith("60") && formattedNumber.startsWith("0")) {
                formattedNumber = "60" + formattedNumber.substring(1);
            } else if (!formattedNumber.startsWith("60")) {
                formattedNumber = "60" + formattedNumber;
            }
            
            String message = "Happy Birthday " + friendName + "! 🎉🎂 " +
                    "Wishing you a day filled with love, joy, and wonderful surprises! " +
                    "May all your dreams come true. Have a fantastic year ahead! 🎈🎊";
            
            Intent intent = new Intent(Intent.ACTION_VIEW);
            String url = "https://api.whatsapp.com/send?phone=" + formattedNumber + 
                    "&text=" + Uri.encode(message);
            intent.setData(Uri.parse(url));
            intent.setPackage("com.whatsapp");
            context.startActivity(intent);
            
        } catch (Exception e) {
            Toast.makeText(context, "Error opening WhatsApp: " + e.getMessage(), 
                    Toast.LENGTH_SHORT).show();
        }
    }
    
    public static boolean isWhatsAppInstalled(Context context) {
        PackageManager pm = context.getPackageManager();
        try {
            pm.getPackageInfo("com.whatsapp", PackageManager.GET_ACTIVITIES);
            return true;
        } catch (PackageManager.NameNotFoundException e) {
            return false;
        }
    }
}
