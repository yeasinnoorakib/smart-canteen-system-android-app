package com.example.canteensystem;

import android.app.Activity;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;

public class OrderHistoryActivity extends Activity {

    private ListView orderHistoryListView;
    private ArrayList<String> orderHistory;
    private ArrayAdapter<String> adapter;
    private DatabaseReference ordersRef;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order_history);

        // Initialize UI
        orderHistoryListView = findViewById(R.id.orderHistoryList);
        orderHistory = new ArrayList<>();
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, orderHistory);
        orderHistoryListView.setAdapter(adapter);

        FirebaseUser currentUser = FirebaseAuth.getInstance().getCurrentUser();
        if (currentUser == null) {
            orderHistory.add("No user logged in.");
            adapter.notifyDataSetChanged();
            return;
        }

        String userId = currentUser.getUid();
        ordersRef = FirebaseDatabase.getInstance().getReference("Orders").child(userId);

        // Fetch orders
        ordersRef.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot dataSnapshot) {
                orderHistory.clear();
                for (DataSnapshot orderSnapshot : dataSnapshot.getChildren()) {
                    String foodName = orderSnapshot.child("foodName").getValue(String.class);
                    String foodPrice = orderSnapshot.child("foodPrice").getValue(String.class);
                    String quantity = orderSnapshot.child("quantity").getValue(String.class);
                    String paymentMethod = orderSnapshot.child("paymentMethod").getValue(String.class);

                    String orderDetails = String.format("%s x %s - %s (%s)", foodName, quantity, foodPrice, paymentMethod);
                    orderHistory.add(orderDetails);
                }
                adapter.notifyDataSetChanged();
            }

            @Override
            public void onCancelled(DatabaseError databaseError) {
                orderHistory.add("Failed to load orders: " + databaseError.getMessage());
                adapter.notifyDataSetChanged();
            }
        });
    }
}
