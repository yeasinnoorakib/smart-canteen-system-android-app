package com.example.canteensystem;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;

public class HomeActivity extends Activity {

    private ListView shopListView;
    private Button orderHistoryButton;
    private String[] shops = {
            "校园味道 (Campus Flavor)", "学子食堂 (Student Cafeteria)", "知味轩 (Taste Pavilion)",
            "书香饭堂 (Scholarly Dining Hall)", "清风小筑 (Gentle Breeze Bistro)", "学府餐厅 (Academy Restaurant)",
            "味满楼 (Flavorful House)", "怡园美食 (Pleasant Garden Delicacies)", "金牛美味 (Golden Bull Delights)",
            "智慧食府 (Wisdom Dining Palace)"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        shopListView = findViewById(R.id.shopListView);
        orderHistoryButton = findViewById(R.id.orderHistoryButton); // Connect to the button in XML

        // Adapter to display list of shops
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, shops);
        shopListView.setAdapter(adapter);

        shopListView.setOnItemClickListener((parent, view, position, id) -> {
            // Open Food List Page when shop is clicked
            Intent intent = new Intent(HomeActivity.this, FoodListActivity.class);
            intent.putExtra("shopIndex", position);  // Pass shop index to FoodListActivity
            startActivity(intent);
        });

        // Set click listener for Order History button
        orderHistoryButton.setOnClickListener(this::onClick);
    }

    private void onClick(View v) {
        // Navigate to Order History Activity
        Intent intent = new Intent(HomeActivity.this, OrderHistoryActivity.class);
        startActivity(intent);
    }
}
