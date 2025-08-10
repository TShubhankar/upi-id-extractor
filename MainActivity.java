package com.example.upiextractor;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // TODO: Implement QR scanning and extract UPI ID
        String upiId = "test@upi"; // Placeholder
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("UPI ID", upiId);
        clipboard.setPrimaryClip(clip);
        Log.d("UPIExtractor", "UPI ID copied: " + upiId);
        finish();
    }
}
