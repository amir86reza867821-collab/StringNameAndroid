package com.example.stringname;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Typeface;
import android.view.Gravity;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {
    static {
        System.loadLibrary("namejoin");
    }

    // تابع اصلی اتصال به کد C++
    public native String combineNames(String lastName, String firstName);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER_HORIZONTAL);
        layout.setPadding(32, 48, 32, 32);
        layout.setLayoutDirection(android.view.View.LAYOUT_DIRECTION_RTL);

        TextView title = new TextView(this);
        title.setText("ترکیب نام و نام خانوادگی");
        title.setTextSize(23);
        title.setTypeface(null, Typeface.BOLD);
        title.setGravity(Gravity.CENTER);
        layout.addView(title, matchWrap());

        EditText lastName = new EditText(this);
        lastName.setSingleLine(true);
        lastName.setHint("نام خانوادگی");
        layout.addView(lastName, matchWrap());

        EditText firstName = new EditText(this);
        firstName.setSingleLine(true);
        firstName.setHint("نام");
        layout.addView(firstName, matchWrap());

        Button button = new Button(this);
        button.setText("نمایش نتیجه");
        layout.addView(button, matchWrap());

        TextView result = new TextView(this);
        result.setTextSize(20);
        result.setGravity(Gravity.CENTER);
        result.setPadding(0, 32, 0, 0);
        layout.addView(result, matchWrap());

        button.setOnClickListener(v -> {
            String last = lastName.getText().toString().trim();
            String first = firstName.getText().toString().trim();

            if (last.isEmpty() || first.isEmpty()) {
                result.setText("لطفاً هر دو کادر را پر کنید.");
            } else {
                result.setText(combineNames(last, first));
            }
        });

        setContentView(layout);
    }

    private LinearLayout.LayoutParams matchWrap() {
        return new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
    }
}
