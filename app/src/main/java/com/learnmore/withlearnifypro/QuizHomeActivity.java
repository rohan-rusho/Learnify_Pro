package com.learnmore.withlearnifypro;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

public class QuizHomeActivity extends AppCompatActivity implements View.OnClickListener {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz_home);

        findViewById(R.id.btn_quiz_science).setOnClickListener(this);
        findViewById(R.id.btn_quiz_tech).setOnClickListener(this);
        findViewById(R.id.btn_quiz_nature).setOnClickListener(this);
        findViewById(R.id.btn_quiz_history).setOnClickListener(this);
        findViewById(R.id.btn_quiz_random).setOnClickListener(this);
        ImageView backArrow = findViewById(R.id.iv_back_arrow);
        backArrow.setOnClickListener(v -> finish());
    }

    @Override
    public void onClick(View v) {
        String category = "";
        int id = v.getId();
        if (id == R.id.btn_quiz_science) {
            category = "Science";
        } else if (id == R.id.btn_quiz_tech) {
            category = "Tech";
        } else if (id == R.id.btn_quiz_nature) {
            category = "Nature";
        } else if (id == R.id.btn_quiz_history) {
            category = "History";
        } else if (id == R.id.btn_quiz_random) {
            category = "Random";
        }

        Intent intent = new Intent(this, QuizActivity.class);
        intent.putExtra("category", category);
        startActivity(intent);
    }
}
