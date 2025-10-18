package com.learnmore.withlearnifypro;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.learnmore.withlearnifypro.model.QuizQuestion;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class QuizActivity extends AppCompatActivity {

    private TextView questionTextView;
    private RadioGroup optionsRadioGroup;
    private RadioButton option1, option2, option3, option4;
    private Button submitButton;
    private List<QuizQuestion> allQuestions;
    private List<QuizQuestion> categoryQuestions;
    private int currentQuestionIndex = 0;
    private int correctAnswers = 0;
    private int wrongAnswers = 0;
    private String category;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz);

        questionTextView = findViewById(R.id.tv_question);
        optionsRadioGroup = findViewById(R.id.rg_options);
        option1 = findViewById(R.id.rb_option1);
        option2 = findViewById(R.id.rb_option2);
        option3 = findViewById(R.id.rb_option3);
        option4 = findViewById(R.id.rb_option4);
        submitButton = findViewById(R.id.btn_submit);

        category = getIntent().getStringExtra("category");

        loadQuizQuestions();
        filterQuestionsByCategory();
        displayQuestion();

        submitButton.setOnClickListener(v -> checkAnswer());
    }

    private void loadQuizQuestions() {
        allQuestions = new ArrayList<>();
        try {
            InputStream is = getAssets().open("quiz.json");
            int size = is.available();
            byte[] buffer = new byte[size];
            is.read(buffer);
            is.close();
            String json = new String(buffer, StandardCharsets.UTF_8);
            JSONArray jsonArray = new JSONArray(json);

            for (int i = 0; i < jsonArray.length(); i++) {
                JSONObject jsonObject = jsonArray.getJSONObject(i);
                String question = jsonObject.getString("question");
                String category = jsonObject.getString("category");
                JSONArray optionsArray = jsonObject.getJSONArray("options");
                String[] options = new String[optionsArray.length()];
                for (int j = 0; j < optionsArray.length(); j++) {
                    options[j] = optionsArray.getString(j);
                }
                String answer = jsonObject.getString("answer");
                allQuestions.add(new QuizQuestion(question, options, answer, category));
            }
        } catch (IOException | JSONException e) {
            e.printStackTrace();
        }
    }

    private void filterQuestionsByCategory() {
        categoryQuestions = new ArrayList<>();
        if (category != null) {
            for (QuizQuestion q : allQuestions) {
                if (category.equalsIgnoreCase(q.getCategory())) {
                    categoryQuestions.add(q);
                }
            }
        }
        Collections.shuffle(categoryQuestions);
    }

    private void displayQuestion() {
        if (currentQuestionIndex < categoryQuestions.size()) {
            QuizQuestion currentQuestion = categoryQuestions.get(currentQuestionIndex);
            questionTextView.setText(currentQuestion.getQuestion());
            option1.setText(currentQuestion.getOptions()[0]);
            option2.setText(currentQuestion.getOptions()[1]);
            option3.setText(currentQuestion.getOptions()[2]);
            option4.setText(currentQuestion.getOptions()[3]);
            optionsRadioGroup.clearCheck();
        } else {
            launchResultsScreen();
        }
    }

    private void checkAnswer() {
        int selectedOptionId = optionsRadioGroup.getCheckedRadioButtonId();
        if (selectedOptionId == -1) {
            Toast.makeText(this, "Please select an answer", Toast.LENGTH_SHORT).show();
            return;
        }

        RadioButton selectedOption = findViewById(selectedOptionId);
        String selectedAnswer = selectedOption.getText().toString();
        String correctAnswer = categoryQuestions.get(currentQuestionIndex).getAnswer();

        if (selectedAnswer.equals(correctAnswer)) {
            correctAnswers++;
        } else {
            wrongAnswers++;
        }

        currentQuestionIndex++;
        displayQuestion();
    }

    private void launchResultsScreen() {
        SharedPreferences sp = getSharedPreferences("userData", MODE_PRIVATE);
        String categoryKey = "points_" + category.toLowerCase();
        int categoryPoints = sp.getInt(categoryKey, 0);
        sp.edit().putInt(categoryKey, categoryPoints + (correctAnswers * 10)).apply();

        Intent intent = new Intent(QuizActivity.this, QuizResultsActivity.class);
        intent.putExtra("correct_answers", correctAnswers);
        intent.putExtra("wrong_answers", wrongAnswers);
        intent.putExtra("total_questions", categoryQuestions.size());
        startActivity(intent);
        finish(); // Finish quiz activity
    }
}
