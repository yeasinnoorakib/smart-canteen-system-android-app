package com.example.canteensystem;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class FeedbackActivity extends Activity {

    private EditText feedbackEditText;
    private Button submitFeedbackButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_feedback);

        feedbackEditText = findViewById(R.id.feedbackEditText);
        submitFeedbackButton = findViewById(R.id.submitFeedbackButton);

        submitFeedbackButton.setOnClickListener(v -> {
            String feedback = feedbackEditText.getText().toString();
            if (!feedback.isEmpty()) {
                // Handle submitting feedback (e.g., save to database or perform other actions)

                // Show a confirmation message
                Toast.makeText(FeedbackActivity.this, "Thanks for your feedback!", Toast.LENGTH_SHORT).show();

                // Navigate to the LoginActivity
                Intent intent = new Intent(FeedbackActivity.this, HomeActivity.class);
                startActivity(intent);

                // Optionally, finish FeedbackActivity so the user can't return to it
                finish();
            } else {
                // Show error if feedback is empty
                feedbackEditText.setError("Please provide your feedback before submitting.");
            }
        });
    }
}
