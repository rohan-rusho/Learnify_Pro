package com.learnmore.withlearnifypro;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.learnmore.withlearnifypro.model.Fact;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class FavoritesActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private FactAdapter factAdapter;
    private List<Fact> favoriteFacts;
    private SharedPreferences sharedPreferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_favorites);

        recyclerView = findViewById(R.id.rv_favorites);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        ImageView backArrow = findViewById(R.id.iv_back_arrow);

        sharedPreferences = getSharedPreferences("userData", MODE_PRIVATE);

        loadFavoriteFacts();

        factAdapter = new FactAdapter(favoriteFacts, this);
        recyclerView.setAdapter(factAdapter);

        backArrow.setOnClickListener(v -> finish());
    }

    private void loadFavoriteFacts() {
        favoriteFacts = new ArrayList<>();
        Map<String, ?> allEntries = sharedPreferences.getAll();

        try {
            InputStream is = getAssets().open("facts.json");
            int size = is.available();
            byte[] buffer = new byte[size];
            is.read(buffer);
            is.close();
            String json = new String(buffer, StandardCharsets.UTF_8);
            JSONArray jsonArray = new JSONArray(json);

            for (Map.Entry<String, ?> entry : allEntries.entrySet()) {
                if (entry.getKey().startsWith("fact_") && (Boolean) entry.getValue()) {
                    int factId = Integer.parseInt(entry.getKey().substring(5));
                    for (int i = 0; i < jsonArray.length(); i++) {
                        JSONObject jsonObject = jsonArray.getJSONObject(i);
                        if (jsonObject.getInt("id") == factId) {
                            favoriteFacts.add(new Fact(
                                    jsonObject.getInt("id"),
                                    jsonObject.getString("title"),
                                    jsonObject.getString("category"),
                                    jsonObject.getString("description")
                            ));
                            break;
                        }
                    }
                }
            }
        } catch (IOException | JSONException e) {
            e.printStackTrace();
        }
    }
}
