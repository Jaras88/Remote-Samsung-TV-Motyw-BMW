package pl.bmw.remote;

import android.app.*;
import android.os.*;
import android.graphics.Color;
import android.view.*;
import android.widget.*;

public class MainActivity extends Activity {

    LinearLayout layout;

    void addButton(String name, int size) {
        Button b = new Button(this);
        b.setText(name);
        b.setTextSize(size);
        b.setTextColor(Color.WHITE);
        b.setBackgroundColor(Color.rgb(25,25,25));
        layout.addView(b);
    }

    @Override
    public void onCreate(Bundle saved) {
        super.onCreate(saved);

        layout = new LinearLayout(this);
        layout.setOrientation(1);
        layout.setPadding(20,30,20,20);
        layout.setBackgroundColor(Color.BLACK);

        TextView logo = new TextView(this);
        logo.setText("BMW  REMOTE");
        logo.setTextSize(30);
        logo.setTextColor(Color.WHITE);
        logo.setGravity(Gravity.CENTER);
        layout.addView(logo);

        addButton("⏻ POWER",24);
        addButton("▲",25);
        addButton("◀     OK     ▶",22);
        addButton("▼",25);
        addButton("VOL +",20);
        addButton("VOL −",20);
        addButton("CH +",20);
        addButton("CH −",20);
        addButton("MUTE",20);

        setContentView(layout);
    }
}
