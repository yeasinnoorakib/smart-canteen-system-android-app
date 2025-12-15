package com.example.canteensystem;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

public class QuantityActivity extends Activity {

    private TextView foodPriceText;
    private EditText quantityEditText;
    private Button confirmButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quantity);

        foodPriceText = findViewById(R.id.quantityFoodPrice);
        quantityEditText = findViewById(R.id.quantityEditText);
        confirmButton = findViewById(R.id.confirmButton);

        // Retrieve intent data
        final String foodName = getIntent().getStringExtra("foodName");
        final String foodPrice = getIntent().getStringExtra("foodPrice");

        // Handle missing intent extras
        final String displayFoodName = (foodName != null) ? foodName : "Unknown Food";
        final String displayFoodPrice = (foodPrice != null) ? foodPrice : "0 RMB";

        // Display food price
        foodPriceText.setText(String.format("Price: %s", displayFoodPrice));

        // Confirm button listener
        confirmButton.setOnClickListener(v -> {
            String inputQuantity = quantityEditText.getText().toString().trim();

            if (inputQuantity.isEmpty()) {
                quantityEditText.setError("Quantity cannot be empty");
            } else {
                try {
                    int quantity = Integer.parseInt(inputQuantity);
                    if (quantity <= 0) {
                        quantityEditText.setError("Quantity must be greater than 0");
                    } else {
                        // Proceed to Payment Page
                        Intent intent = new Intent(QuantityActivity.this, PaymentActivity.class);
                        intent.putExtra("foodName", displayFoodName);
                        intent.putExtra("foodPrice", displayFoodPrice);
                        intent.putExtra("quantity", String.valueOf(quantity));
                        startActivity(intent);
                    }
                } catch (NumberFormatException e) {
                    quantityEditText.setError("Invalid quantity");
                }
            }
        });
    }
}
