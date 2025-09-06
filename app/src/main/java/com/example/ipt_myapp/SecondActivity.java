package com.example.ipt_myapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class SecondActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        TextView secondText = findViewById(R.id.secondText);
        Button backButton = findViewById(R.id.backButton);

        String page = getIntent().getStringExtra("page");
        if ("signin".equals(page)) {
            secondText.setText("Welcome! You clicked Sign In.");
        } else if ("create".equals(page)) {
            secondText.setText("Create Account page.");
        } else if ("terms".equals(page)) {
            secondText.setText("Terms and Conditions page.");
        }

        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }
}
