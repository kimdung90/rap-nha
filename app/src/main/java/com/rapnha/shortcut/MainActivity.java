package com.rapnha.shortcut;

import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import java.util.List;

public class MainActivity extends Activity {

    private String targetUrl;
    private boolean autoOpened = false;

    // Package chính thức của trình duyệt BrowseHere trên Android TV / Mi Box
    private static final String BROWSEHERE_PACKAGE = "com.tcl.browser";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        targetUrl = getString(R.string.target_url).trim();

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        layout.setBackgroundColor(Color.parseColor("#141414"));
        layout.setPadding(64, 64, 64, 64);

        TextView title = new TextView(this);
        title.setText("RẠP NHÀ");
        title.setTextColor(Color.parseColor("#E50914"));
        title.setTextSize(36);
        title.setGravity(Gravity.CENTER);
        layout.addView(title);

        TextView urlText = new TextView(this);
        urlText.setText(targetUrl);
        urlText.setTextColor(Color.parseColor("#CCCCCC"));
        urlText.setTextSize(16);
        urlText.setGravity(Gravity.CENTER);
        urlText.setPadding(0, 16, 0, 40);
        layout.addView(urlText);

        Button btnOpen = new Button(this);
        btnOpen.setText("Mở bằng BrowseHere");
        btnOpen.setTextSize(18);
        btnOpen.setAllCaps(false);
        btnOpen.setPadding(48, 24, 48, 24);
        btnOpen.setOnClickListener(v -> openInBrowser());
        layout.addView(btnOpen);

        setContentView(layout);
        btnOpen.requestFocus();

        // Chờ Activity hiện rõ trên màn hình Mi Box rồi mới mở thẳng BrowseHere
        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            if (!autoOpened && !isFinishing()) {
                autoOpened = true;
                openInBrowser();
            }
        }, 350);
    }

    private void openInBrowser() {
        try {
            Uri uri = Uri.parse(targetUrl);

            // 1. Ưu tiên mở thẳng bằng BrowseHere (com.tcl.browser)
            Intent browseHereIntent = new Intent(Intent.ACTION_VIEW, uri);
            browseHereIntent.addCategory(Intent.CATEGORY_BROWSABLE);
            browseHereIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            browseHereIntent.setPackage(BROWSEHERE_PACKAGE);

            try {
                startActivity(browseHereIntent);
                finish();
                return;
            } catch (Exception ignored) {
                // Fallback nếu không tìm thấy BrowseHere
            }

            // 2. Fallback: mở trình duyệt khác không phải Cốc Cốc
            Intent baseIntent = new Intent(Intent.ACTION_VIEW, uri);
            baseIntent.addCategory(Intent.CATEGORY_BROWSABLE);
            baseIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);

            PackageManager pm = getPackageManager();
            List<ResolveInfo> resolved = pm.queryIntentActivities(baseIntent, PackageManager.MATCH_DEFAULT_ONLY);
            for (ResolveInfo info : resolved) {
                if (info.activityInfo != null && info.activityInfo.packageName != null) {
                    String pkg = info.activityInfo.packageName;
                    if (!pkg.toLowerCase().contains("coccoc")) {
                        Intent fallback = new Intent(baseIntent);
                        fallback.setPackage(pkg);
                        startActivity(fallback);
                        finish();
                        return;
                    }
                }
            }

            startActivity(baseIntent);
            finish();
        } catch (Exception e) {
            Toast.makeText(this, "Không mở được link: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }
}
