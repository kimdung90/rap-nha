package com.rapnha.shortcut;

import android.app.Activity;
import android.content.ActivityNotFoundException;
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
                intent.addCategory(Intent.CATEGORY_BROWSABLE);
                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                startActivity(intent);
                launched = true;
                break;
            } catch (ActivityNotFoundException ignored) {
                // Thử gói Cốc Cốc tiếp theo nếu chưa cài bản này
            } catch (Exception ignored) {
            }
        }

        if (!launched) {
            try {
                Intent fallback = new Intent(Intent.ACTION_VIEW, uri);
                fallback.addCategory(Intent.CATEGORY_BROWSABLE);
                fallback.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                startActivity(fallback);
            } catch (Exception e) {
                Toast.makeText(this, "Không tìm thấy trình duyệt để mở Rạp Nhà", Toast.LENGTH_LONG).show();
            }
        }

        finish();
    }
}
