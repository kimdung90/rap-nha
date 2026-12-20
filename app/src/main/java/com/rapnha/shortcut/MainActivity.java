package com.rapnha.shortcut;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Toast;

public class MainActivity extends Activity {

    private static final String[] COCCOC_PACKAGES = new String[] {
        "com.coccoc.trinhduyet_tv",
        "com.coccoc.trinhduyet_tvlite",
        "com.coccoc.trinhduyet"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        String url = getString(R.string.target_url).trim();
        Uri uri = Uri.parse(url);

        boolean launched = false;
        for (String pkg : COCCOC_PACKAGES) {
            try {
                Intent intent = new Intent(Intent.ACTION_VIEW, uri);
                intent.setPackage(pkg);
                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TOP);
                if (intent.resolveActivity(getPackageManager()) != null) {
                    startActivity(intent);
                    launched = true;
                    break;
                }
            } catch (Exception ignored) {
            }
        }

        if (!launched) {
            try {
                Intent fallback = new Intent(Intent.ACTION_VIEW, uri);
                fallback.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(fallback);
                launched = true;
            } catch (Exception e) {
                Toast.makeText(this, "Lỗi mở link: " + e.getMessage(), Toast.LENGTH_LONG).show();
            }
        }

        if (launched) {
            overridePendingTransition(0, 0);
            finish();
        }
    }
}
