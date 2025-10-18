package com.learnmore.withlearnifypro;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.learnmore.withlearnifypro.model.Fact;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

public class FactDetailActivity extends AppCompatActivity {

    private TextView title, category, description;
    private Button addToFavorites, startQuizButton;
    private Fact currentFact;
    private SharedPreferences sharedPreferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_fact_detail);

        title = findViewById(R.id.tv_fact_detail_title);
        category = findViewById(R.id.tv_fact_detail_category);
        description = findViewById(R.id.tv_fact_detail_description);
        addToFavorites = findViewById(R.id.btn_add_to_favorites);
        startQuizButton = findViewById(R.id.btn_start_quiz);
        ImageView backArrow = findViewById(R.id.iv_back_arrow);

        sharedPreferences = getSharedPreferences("userData", MODE_PRIVATE);

        int factId = getIntent().getIntExtra("fact_id", -1);
        if (factId != -1) {
            loadFactDetails(factId);
        }

        updateFavoritesButton();

        addToFavorites.setOnClickListener(v -> toggleFavorite());

        startQuizButton.setOnClickListener(v -> {
            if (currentFact != null) {
                Intent intent = new Intent(FactDetailActivity.this, QuizActivity.class);
                intent.putExtra("category", currentFact.getCategory());
                startActivity(intent);
            }
        });

        backArrow.setOnClickListener(v -> finish());
    }

    private void loadFactDetails(int factId) {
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
                if (jsonObject.getInt("id") == factId) {
                    currentFact = new Fact(
                            jsonObject.getInt("id"),
                            jsonObject.getString("title"),
                            jsonObject.getString("category"),
                            jsonObject.getString("description")
                    );
                    break;
                }
            }

            if (currentFact != null) {
                title.setText(currentFact.getTitle());
                category.setText(currentFact.getCategory());
                description.setText(currentFact.getDescription());
                updateFavoritesButton();
            }
        } catch (IOException | JSONException e) {
            e.printStackTrace();
        }
    }

    private void toggleFavorite() {
        if (currentFact == null) return;

        boolean isFavorite = sharedPreferences.getBoolean("fact_" + currentFact.getId(), false);
        sharedPreferences.edit().putBoolean("fact_" + currentFact.getId(), !isFavorite).apply();
        updateFavoritesButton();

        String message = !isFavorite ? "Added to favorites" : "Removed from favorites";
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }

    private void updateFavoritesButton() {
        if (currentFact == null) return;

        boolean isFavorite = sharedPreferences.getBoolean("fact_" + currentFact.getId(), false);
        addToFavorites.setActivated(isFavorite);
        if (isFavorite) {
            addToFavorites.setText(R.string.remove_from_favorites);
        } else {
            addToFavorites.setText(R.string.add_to_favorites);
        }
    }
}
