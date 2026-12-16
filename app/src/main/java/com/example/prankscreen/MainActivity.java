package com.example.prankscreen;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.Gravity;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import java.util.Locale;
import java.util.Random;

public class MainActivity extends Activity {
    private final Handler handler = new Handler(Looper.getMainLooper());
    private final Random random = new Random();
    private final StringBuilder output = new StringBuilder();
    private final String[] lines = {
        "loading imaginary pixels",
        "decoding rubber ducks",
        "checking banana firewall",
        "compiling imaginary code",
        "rearranging virtual confetti",
        "running prank simulation",
        "generating random numbers"
    };
    private TextView console;
    private TextView status;
    private ScrollView scroll;
    private long endTime;

    private final Runnable tick = new Runnable() {
        @Override public void run() {
            long remaining = endTime - SystemClock.elapsedRealtime();
            if (remaining <= 0) {
                finish();
                return;
            }
            status.setText(String.format(Locale.US, "PRANK SIMULATION - no changes made\nCloses in %d seconds",
                    (remaining + 999) / 1000));
            output.append(String.format(Locale.US, "[%04X] %s... OK\n",
                    random.nextInt(65536), lines[random.nextInt(lines.length)]));
            if (output.length() > 8000) {
                output.delete(0, output.indexOf("\n") + 1);
            }
            console.setText(output);
            scroll.post(() -> scroll.fullScroll(ScrollView.FOCUS_DOWN));
            handler.postDelayed(this, 250);
        }
    };

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(24, 24, 24, 24);
        layout.setBackgroundColor(Color.BLACK);

        status = new TextView(this);
        status.setTextColor(Color.WHITE);
        status.setTextSize(16);
        status.setGravity(Gravity.CENTER);
        layout.addView(status);

        scroll = new ScrollView(this);
        console = new TextView(this);
        console.setTextColor(Color.GREEN);
        console.setTypeface(Typeface.MONOSPACE);
        console.setTextSize(14);
        scroll.addView(console);
        layout.addView(scroll, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, 0, 1));

        Button close = new Button(this);
        close.setText("Close prank");
        close.setOnClickListener(v -> finish());
        layout.addView(close);
        setContentView(layout);

        endTime = state == null ? SystemClock.elapsedRealtime() + 60_000 : state.getLong("endTime");
        handler.post(tick);
    }

    @Override protected void onSaveInstanceState(Bundle state) {
        state.putLong("endTime", endTime);
        super.onSaveInstanceState(state);
    }

    @Override protected void onDestroy() {
        handler.removeCallbacksAndMessages(null);
        super.onDestroy();
    }
}
