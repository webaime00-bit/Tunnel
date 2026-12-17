package com.tunnelvpn.app;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {
    private TextView status;
    @Override public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        LinearLayout page = new LinearLayout(this);
        page.setOrientation(LinearLayout.VERTICAL);
        page.setGravity(Gravity.CENTER);
        page.setPadding(28, 28, 28, 28);
        page.setBackgroundColor(Color.rgb(7,20,38));

        TextView title = new TextView(this);
        title.setText("Tunnel VPN"); title.setTextColor(Color.WHITE);
        title.setTextSize(30); title.setTypeface(null, Typeface.BOLD);
        title.setGravity(Gravity.CENTER);
        page.addView(title, new LinearLayout.LayoutParams(-1, -2));

        TextView subtitle = new TextView(this);
        subtitle.setText("Fast • Secure • Simple"); subtitle.setTextColor(Color.LTGRAY);
        subtitle.setTextSize(15); subtitle.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams sp = new LinearLayout.LayoutParams(-1, -2); sp.topMargin = 12;
        page.addView(subtitle, sp);

        status = new TextView(this);
        status.setText("Not connected"); status.setTextColor(Color.rgb(22,199,132));
        status.setTextSize(20); status.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams st = new LinearLayout.LayoutParams(-1, -2); st.topMargin = 52;
        page.addView(status, st);

        Button connect = new Button(this);
        connect.setText("CONNECT");
        LinearLayout.LayoutParams bp = new LinearLayout.LayoutParams(-1, -2); bp.topMargin = 28;
        page.addView(connect, bp);
        connect.setOnClickListener(v -> status.setText("Demo screen — VPN server not configured"));

        TextView note = new TextView(this);
        note.setText("Starter project only. A real VPN connection requires a configured VPN server and protocol implementation.");
        note.setTextColor(Color.LTGRAY); note.setTextSize(13); note.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams np = new LinearLayout.LayoutParams(-1, -2); np.topMargin = 36;
        page.addView(note, np);
        setContentView(page);
    }
}
