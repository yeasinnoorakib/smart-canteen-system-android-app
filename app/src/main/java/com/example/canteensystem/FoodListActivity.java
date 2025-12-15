package com.example.canteensystem;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import java.util.HashMap;
import java.util.Map;

public class FoodListActivity extends Activity {

    private ListView foodListView;
    private String[] foodItems;
    private String[] foodPrices;
    private static final Map<Integer, String[]> foodData = new HashMap<>();
    private static final Map<Integer, String[]> foodPriceData = new HashMap<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_food_list);

        foodListView = findViewById(R.id.foodListView);

        // Initialize food data for each shop
        initializeFoodData();

        // Retrieve shopIndex from intent
        int shopIndex = getIntent().getIntExtra("shopIndex", -1);

        if (!foodData.containsKey(shopIndex)) {
            foodItems = new String[]{"No items available for this shop."};
            foodPrices = new String[]{"0 RMB"};
        } else {
            foodItems = foodData.get(shopIndex);
            foodPrices = foodPriceData.get(shopIndex);
        }

        // Set adapter for ListView
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, foodItems);
        foodListView.setAdapter(adapter);

        // Set click listener for ListView items
        foodListView.setOnItemClickListener((parent, view, position, id) -> {
            Intent intent = new Intent(FoodListActivity.this, QuantityActivity.class);
            intent.putExtra("foodName", foodItems[position]);
            intent.putExtra("foodPrice", foodPrices[position]);
            startActivity(intent);
        });
    }

    /**
     * Initializes food items and prices for each shop.
     */
    private void initializeFoodData() {
        foodData.put(0, new String[]{
                "麻辣香锅 (Spicy Stir-fry Pot)", "红烧肉 (Braised Pork)", "糖醋排骨 (Sweet and Sour Ribs)",
                "酸辣粉 (Hot and Sour Noodles)", "番茄炒蛋 (Tomato Scrambled Eggs)"
        });
        foodPriceData.put(0, new String[]{"12 RMB", "15 RMB", "10 RMB", "8 RMB", "6 RMB"});

        foodData.put(1, new String[]{
                "炖牛肉 (Braised Beef)", "肉末茄子 (Minced Pork with Eggplant)", "鸡肉炒面 (Chicken Fried Noodles)",
                "红烧鲫鱼 (Braised Carp)", "芥兰炒牛肉 (Kale Stir-fried with Beef)"
        });
        foodPriceData.put(1, new String[]{"14 RMB", "10 RMB", "12 RMB", "18 RMB", "20 RMB"});

        foodData.put(2, new String[]{
                "酱爆鸡丁 (Kung Pao Chicken)", "羊肉串 (Lamb Skewers)", "肉夹馍 (Chinese Meat Sandwich)",
                "锅包肉 (Sweet and Sour Pork)", "干锅菜花 (Dry Pot Cauliflower)"
        });
        foodPriceData.put(2, new String[]{"16 RMB", "12 RMB", "18 RMB", "15 RMB", "10 RMB"});

        foodData.put(3, new String[]{
                "蘑菇炒牛肝菌 (Mushroom Stir-fry with Beef Liver Fungus)", "铁板豆腐 (Sizzling Tofu)", "酸辣土豆丝 (Hot and Sour Shredded Potatoes)",
                "鱼香茄子 (Fish-flavored Eggplant)", "皮蛋豆腐 (Century Egg Tofu)"
        });
        foodPriceData.put(3, new String[]{"14 RMB", "12 RMB", "8 RMB", "10 RMB", "6 RMB"});

        foodData.put(4, new String[]{
                "香辣鱿鱼 (Spicy Squid)", "锅贴 (Potstickers)", "牛肉面 (Beef Noodles)",
                "豆芽炒肉 (Stir-fried Bean Sprouts with Pork)", "爆炒虾仁 (Stir-fried Shrimp)"
        });
        foodPriceData.put(4, new String[]{"18 RMB", "10 RMB", "14 RMB", "12 RMB", "16 RMB"});

        foodData.put(5, new String[]{
                "红烧牛肉面 (Braised Beef Noodles)", "豆腐炒蘑菇 (Tofu Stir-fried with Mushrooms)", "鸡胸肉沙拉 (Chicken Breast Salad)",
                "酱香鸭 (Sauced Duck)", "叉烧包 (Char Siu Bun)"
        });
        foodPriceData.put(5, new String[]{"14 RMB", "10 RMB", "12 RMB", "18 RMB", "20 RMB"});

        foodData.put(6, new String[]{
                "西红柿牛腩 (Tomato Braised Beef Brisket)", "牛肉卷 (Beef Rolls)", "鱼香鸡丝 (Fish-flavored Shredded Chicken)",
                "酸辣小黄鱼 (Hot and Sour Yellow Croaker)", "清炒虾仁 (Stir-fried Shrimp)"
        });
        foodPriceData.put(6, new String[]{"16 RMB", "14 RMB", "10 RMB", "12 RMB", "14 RMB"});

        foodData.put(7, new String[]{
                "红烧狮子头 (Braised Lion's Head Meatballs)", "水煮鱼 (Boiled Fish in Spicy Sauce)", "炸春卷 (Spring Rolls)",
                "干煸四季豆 (Dry-fried Green Beans)", "凉拌茄子 (Cold Eggplant Salad)"
        });
        foodPriceData.put(7, new String[]{"18 RMB", "20 RMB", "10 RMB", "12 RMB", "8 RMB"});

        foodData.put(8, new String[]{
                "蒸饺 (Steamed Dumplings)", "豆腐蒸蛋 (Steamed Tofu and Egg)", "醪糟小炒 (Stir-fried Fermented Rice)",
                "皮蛋豆腐 (Century Egg with Tofu)", "卤肉饭 (Braised Pork Rice)"
        });
        foodPriceData.put(8, new String[]{"10 RMB", "12 RMB", "14 RMB", "8 RMB", "16 RMB"});

        foodData.put(9, new String[]{
                "五花肉炖豆腐 (Braised Pork Belly with Tofu)", "咸蛋黄炒空心菜 (Stir-fried Water Spinach with Salted Egg Yolk)", "牛肉炒米粉 (Beef Stir-fried Rice Noodles)",
                "干锅兔 (Dry Pot Rabbit)", "榴莲炒饭 (Durian Fried Rice)"
        });
        foodPriceData.put(9, new String[]{"14 RMB", "10 RMB", "12 RMB", "18 RMB", "20 RMB"});
    }
}
