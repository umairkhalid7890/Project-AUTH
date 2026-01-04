package com.example.loginapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

/**
 * LandingActivity - Home/Dashboard Screen
 * Displayed after successful login
 */
public class LandingActivity extends AppCompatActivity {

    private TextView tvWelcome, tvUserInfo;
    private Button btnLogout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_landing);

        initializeViews();

        // Get username from intent
        Intent intent = getIntent();
        String username = intent.getStringExtra("USERNAME");
        
        if (username != null) {
            tvWelcome.setText("Welcome, " + username + "!");
            tvUserInfo.setText("You have successfully logged in to the application.");
        }

        setupClickListeners();
    }

    private void initializeViews() {
        tvWelcome = findViewById(R.id.tvWelcome);
        tvUserInfo = findViewById(R.id.tvUserInfo);
        btnLogout = findViewById(R.id.btnLogout);
    }

    private void setupClickListeners() {
        btnLogout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                performLogout();
            }
        });
    }

    private void performLogout() {
        // Clear activity stack and go back to login
        Intent intent = new Intent(LandingActivity.this, MainActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }

    @Override
    public void onBackPressed() {
        // Prevent going back to login screen
        // User must logout to return to login
        super.onBackPressed();
    }
}
