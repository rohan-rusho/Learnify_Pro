package com.learnmore.withlearnifypro;

import android.os.Bundle;
import android.widget.TextView;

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

public class CategoryActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private FactAdapter factAdapter;
    private List<Fact> categoryFacts;
    private TextView categoryTitle;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_category);

        recyclerView = findViewById(R.id.rv_category_facts);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        categoryTitle = findViewById(R.id.tv_category_title);

        String category = getIntent().getStringExtra("category_name");
        if (category != null) {
            categoryTitle.setText(category);
            loadCategoryFacts(category);
        }

        factAdapter = new FactAdapter(categoryFacts, this);
        recyclerView.setAdapter(factAdapter);
    }

    private void loadCategoryFacts(String category) {
        categoryFacts = new ArrayList<>();
        try {
            InputStream is = getAssets().open("facts.json");
            int size = is.available();
            byte[] buffer = new byte[size];
            is.read(buffer);
            is.close();
            String json = new String(buffer, StandardCharsets.UTF_8);
            JSONArray jsonArray = new JSONArray(json);

            for (int i = 0; i < jsonArray.length(); i++) {
                JSONObject jsonObject = jsonArray.getJSONObject(i);
                if (jsonObject.getString("category").equalsIgnoreCase(category)) {
                    categoryFacts.add(new Fact(
                            jsonObject.getInt("id"),
                            jsonObject.getString("title"),
                            jsonObject.getString("category"),
                            jsonObject.getString("description")
                    ));
                }
            }
        } catch (IOException | JSONException e) {
            e.printStackTrace();
        }
    }
}
