package com.learnmore.withlearnifypro;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.ConcatAdapter;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.learnmore.withlearnifypro.model.Fact;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class HomeActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private FactAdapter factAdapter;
    private LoadMoreAdapter loadMoreAdapter;
    private ConcatAdapter concatAdapter;
    private List<Fact> allFacts;
    private List<Fact> displayedFacts;
    private EditText searchEditText;
    private ImageView settingsButton;
    private ImageButton clearSearchButton;
    private int factsToShow = 5;
    private static final int FACTS_PER_PAGE = 5;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        recyclerView = findViewById(R.id.rv_facts);
        searchEditText = findViewById(R.id.et_search);
        settingsButton = findViewById(R.id.iv_settings);
        clearSearchButton = findViewById(R.id.btn_clear_search);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        loadAllFacts();
        displayedFacts = new ArrayList<>();
        updateDisplayedFacts();

        factAdapter = new FactAdapter(displayedFacts, this);
        loadMoreAdapter = new LoadMoreAdapter(v -> loadMoreFacts());

        concatAdapter = new ConcatAdapter(factAdapter, loadMoreAdapter);
        recyclerView.setAdapter(concatAdapter);

        checkIfMoreFactsExist();

        settingsButton.setOnClickListener(v -> {
            Intent intent = new Intent(HomeActivity.this, AboutActivity.class);
            startActivity(intent);
        });

        clearSearchButton.setOnClickListener(v -> searchEditText.setText(""));

        searchEditText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) { }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filterFacts(s.toString());
                clearSearchButton.setVisibility(s.length() > 0 ? View.VISIBLE : View.GONE);
            }

            @Override
            public void afterTextChanged(Editable s) { }
        });

        BottomNavigationView bottomNavigationView = findViewById(R.id.bottom_navigation);
        bottomNavigationView.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();
            if (itemId == R.id.navigation_home) {
                // Current activity, do nothing
            } else if (itemId == R.id.navigation_quiz) {
                startActivity(new Intent(HomeActivity.this, QuizHomeActivity.class));
            } else if (itemId == R.id.navigation_favorites) {
                startActivity(new Intent(HomeActivity.this, FavoritesActivity.class));
            } else if (itemId == R.id.navigation_progress) {
                startActivity(new Intent(HomeActivity.this, ProgressActivity.class));
            } else if (itemId == R.id.navigation_about) {
                startActivity(new Intent(HomeActivity.this, AboutActivity.class));
            }
            return true;
        });
    }

    private void loadAllFacts() {
        allFacts = new ArrayList<>();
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
                allFacts.add(new Fact(
                        jsonObject.getInt("id"),
                        jsonObject.getString("title"),
                        jsonObject.getString("category"),
                        jsonObject.getString("description")
                ));
            }
        } catch (IOException | JSONException e) {
            e.printStackTrace();
        }
    }

    private void updateDisplayedFacts() {
        displayedFacts.clear();
        for (int i = 0; i < factsToShow && i < allFacts.size(); i++) {
            displayedFacts.add(allFacts.get(i));
        }
    }

    private void loadMoreFacts() {
        factsToShow += FACTS_PER_PAGE;
        updateDisplayedFacts();
        factAdapter.notifyDataSetChanged();
        checkIfMoreFactsExist();
    }

    private void checkIfMoreFactsExist() {
        if (factsToShow >= allFacts.size()) {
            if (concatAdapter.getAdapters().contains(loadMoreAdapter)) {
                concatAdapter.removeAdapter(loadMoreAdapter);
            }
        } else {
            if (!concatAdapter.getAdapters().contains(loadMoreAdapter)) {
                concatAdapter.addAdapter(loadMoreAdapter);
            }
        }
    }

    private void filterFacts(String query) {
        List<Fact> filteredList = new ArrayList<>();
        if (query.isEmpty()) {
            updateDisplayedFacts();
            factAdapter.filterList(displayedFacts);
            checkIfMoreFactsExist();
        } else {
            for (Fact fact : allFacts) {
                if (fact.getTitle().toLowerCase().contains(query.toLowerCase()) ||
                    fact.getDescription().toLowerCase().contains(query.toLowerCase()) ||
                    fact.getCategory().toLowerCase().contains(query.toLowerCase())) {
                    filteredList.add(fact);
                }
            }
            factAdapter.filterList(filteredList);
            if (concatAdapter.getAdapters().contains(loadMoreAdapter)) {
                concatAdapter.removeAdapter(loadMoreAdapter);
            }
        }
    }
}
