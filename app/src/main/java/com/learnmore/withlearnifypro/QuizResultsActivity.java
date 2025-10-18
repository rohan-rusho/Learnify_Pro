package com.learnmore.withlearnifypro;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Arrays;
import java.util.concurrent.TimeUnit;

import nl.dionsegijn.konfetti.core.Party;
import nl.dionsegijn.konfetti.core.PartyFactory;
import nl.dionsegijn.konfetti.core.Position;
import nl.dionsegijn.konfetti.core.emitter.Emitter;
import nl.dionsegijn.konfetti.core.emitter.EmitterConfig;
import nl.dionsegijn.konfetti.xml.KonfettiView;

public class QuizResultsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz_results);

        TextView scoreDetails = findViewById(R.id.tv_score_details);
        Button backToHome = findViewById(R.id.btn_back_to_home);
        KonfettiView konfettiView = findViewById(R.id.konfettiView_results);

        int correctAnswers = getIntent().getIntExtra("correct_answers", 0);
        int wrongAnswers = getIntent().getIntExtra("wrong_answers", 0);
        int totalQuestions = getIntent().getIntExtra("total_questions", 0);

        String scoreText = String.format(
                "Correct: %d\nWrong: %d\nTotal: %d",
                correctAnswers,
                wrongAnswers,
                totalQuestions
        );
        scoreDetails.setText(scoreText);

        backToHome.setOnClickListener(v -> {
            Intent intent = new Intent(QuizResultsActivity.this, HomeActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish();
        });

        celebrate(konfettiView);
    }

    private void celebrate(KonfettiView konfettiView) {
        EmitterConfig emitterConfig = new Emitter(1500, TimeUnit.MILLISECONDS).perSecond(350);
        konfettiView.start(
                new PartyFactory(emitterConfig)
                        .spread(360)
                        .colors(Arrays.asList(0xfce18a, 0xff726d, 0xf4306d, 0xb48def))
                        .setSpeedBetween(0f, 15f)
                        .position(new Position.Relative(0.5, 0.3))
                        .build()
        );
    }
}
