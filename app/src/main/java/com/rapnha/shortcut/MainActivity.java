package com.rapnha.shortcut;

import android.app.Activity;
import android.content.Intent;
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

public class MainActivity extends Activity {

    private String targetUrl;
    private boolean autoOpened = false;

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
        btnOpen.setText("Mở bằng trình duyệt / Cốc Cốc");
        btnOpen.setTextSize(18);
        btnOpen.setAllCaps(false);
        btnOpen.setPadding(48, 24, 48, 24);
        btnOpen.setOnClickListener(v -> openInBrowser());
        layout.addView(btnOpen);

        setContentView(layout);
        btnOpen.requestFocus();

        // Chờ Activity hiện rõ trên màn hình Mi Box rồi mới gọi trình duyệt
        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            if (!autoOpened && !isFinishing()) {
                autoOpened = true;
                openInBrowser();
            }
        }, 350);
    }

    private void openInBrowser() {
        try {
            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(targetUrl));
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            Intent chooser = Intent.createChooser(intent, "Chọn Cốc Cốc TV để mở Rạp Nhà");
            startActivity(chooser);
        } catch (Exception e) {
            Toast.makeText(this, "Không mở được link: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }
}
