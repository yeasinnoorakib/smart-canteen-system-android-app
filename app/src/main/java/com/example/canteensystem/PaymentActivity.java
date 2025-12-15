package com.example.canteensystem;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.HashMap;
import java.util.Map;

public class PaymentActivity extends Activity {

    private Button alipayButton, wechatButton, cashButton;
    private FirebaseAuth firebaseAuth;
    private DatabaseReference ordersRef;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_payment);

        firebaseAuth = FirebaseAuth.getInstance();
        FirebaseUser currentUser = firebaseAuth.getCurrentUser();

        if (currentUser == null) {
            Toast.makeText(this, "User not logged in!", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        String userId = currentUser.getUid();
        ordersRef = FirebaseDatabase.getInstance().getReference("Orders").child(userId);

        alipayButton = findViewById(R.id.alipayButton);
        wechatButton = findViewById(R.id.wechatButton);
        cashButton = findViewById(R.id.cashButton);

        String foodName = getIntent().getStringExtra("foodName");
        String foodPrice = getIntent().getStringExtra("foodPrice");
        String quantity = getIntent().getStringExtra("quantity");

        if (foodName == null || foodPrice == null || quantity == null) {
            Toast.makeText(this, "Order details are missing!", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        alipayButton.setOnClickListener(v -> saveOrderToFirebase("Alipay", foodName, foodPrice, quantity));
        wechatButton.setOnClickListener(v -> saveOrderToFirebase("WeChat Pay", foodName, foodPrice, quantity));
        cashButton.setOnClickListener(v -> saveOrderToFirebase("Cash", foodName, foodPrice, quantity));
    }

    private void saveOrderToFirebase(String paymentMethod, String foodName, String foodPrice, String quantity) {
        String orderId = ordersRef.push().getKey();
        if (orderId != null) {
            Map<String, String> orderDetails = new HashMap<>();
            orderDetails.put("foodName", foodName);
            orderDetails.put("foodPrice", foodPrice);
            orderDetails.put("quantity", quantity);
            orderDetails.put("paymentMethod", paymentMethod);

            ordersRef.child(orderId).setValue(orderDetails)
                    .addOnSuccessListener(aVoid -> {
                        System.out.println("Order saved successfully.");
                        Toast.makeText(this, "Payment Successful with " + paymentMethod, Toast.LENGTH_LONG).show();
                        navigateToFeedback(paymentMethod);
                    })
                    .addOnFailureListener(e -> {
                        System.err.println("Failed to save order: " + e.getMessage());
                        Toast.makeText(this, "Failed to save order.", Toast.LENGTH_SHORT).show();
                    });
        } else {
            Toast.makeText(this, "Failed to generate order ID.", Toast.LENGTH_SHORT).show();
        }
    }

    private void navigateToFeedback(String paymentMethod) {
        System.out.println("Navigating to FeedbackActivity.");
        Intent intent = new Intent(PaymentActivity.this, FeedbackActivity.class);
        intent.putExtra("paymentMethod", paymentMethod);
        startActivity(intent);
        finish();
    }
}
