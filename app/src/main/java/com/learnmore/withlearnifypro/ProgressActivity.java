package com.learnmore.withlearnifypro;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.github.lzyzsd.circleprogress.CircleProgress;

import org.json.JSONArray;
import org.json.JSONException;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ProgressActivity extends AppCompatActivity {

    private CircleProgress circleProgressFacts;
    private TextView totalPointsTextView;
    private RecyclerView pointsBreakdownRecyclerView;
    private ProgressBreakdownAdapter breakdownAdapter;
    private SharedPreferences sharedPreferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_progress);

        circleProgressFacts = findViewById(R.id.circle_progress_facts);
        totalPointsTextView = findViewById(R.id.tv_total_points);
        pointsBreakdownRecyclerView = findViewById(R.id.rv_points_breakdown);
        pointsBreakdownRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        ImageView backArrow = findViewById(R.id.iv_back_arrow);

        sharedPreferences = getSharedPreferences("userData", MODE_PRIVATE);

        updateProgress();

        backArrow.setOnClickListener(v -> finish());
    }

    private void updateProgress() {
        Map<String, ?> allEntries = sharedPreferences.getAll();
        int totalPoints = 0;
        List<Map.Entry<String, Integer>> categoryPoints = new ArrayList<>();

        for (Map.Entry<String, ?> entry : allEntries.entrySet()) {
            if (entry.getKey().startsWith("points_")) {
                int points = (Integer) entry.getValue();
                totalPoints += points;
                categoryPoints.add((Map.Entry<String, Integer>) entry);
            }
        }

        totalPointsTextView.setText(String.valueOf(totalPoints));

        breakdownAdapter = new ProgressBreakdownAdapter(categoryPoints);
        pointsBreakdownRecyclerView.setAdapter(breakdownAdapter);

        int learnedFactsCount = 0;
        for (Map.Entry<String, ?> entry : allEntries.entrySet()) {
            if (entry.getKey().startsWith("fact_") && entry.getValue() instanceof Boolean && (Boolean) entry.getValue()) {
                learnedFactsCount++;
            }
        }

        int totalFacts = getTotalFactsCount();
        if (totalFacts > 0) {
            int progress = (int) ((learnedFactsCount / (float) totalFacts) * 100);
            circleProgressFacts.setProgress(progress);
        } else {
            circleProgressFacts.setProgress(0);
        }
    }

    private int getTotalFactsCount() {
        try {
            InputStream is = getAssets().open("facts.json");
            int size = is.available();
            byte[] buffer = new byte[size];
            is.read(buffer);
            is.close();
            String json = new String(buffer, StandardCharsets.UTF_8);
            JSONArray jsonArray = new JSONArray(json);
            return jsonArray.length();
        } catch (IOException | JSONException e) {
            e.printStackTrace();
            return 0;
        }
    }
}
