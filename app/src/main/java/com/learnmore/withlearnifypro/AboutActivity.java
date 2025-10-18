package com.learnmore.withlearnifypro;

import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputEditText;

public class AboutActivity extends AppCompatActivity {

    private TextInputEditText nameEditText, ageEditText;
    private Button saveButton, resetButton;
    private SharedPreferences sharedPreferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_about);

        nameEditText = findViewById(R.id.et_name);
        ageEditText = findViewById(R.id.et_age);
        saveButton = findViewById(R.id.btn_save);
        resetButton = findViewById(R.id.btn_reset);
        ImageView backArrow = findViewById(R.id.iv_back_arrow);

        sharedPreferences = getSharedPreferences("userData", MODE_PRIVATE);

        loadUserData();

        saveButton.setOnClickListener(v -> saveUserData());
        resetButton.setOnClickListener(v -> showResetConfirmationDialog());
        backArrow.setOnClickListener(v -> finish());
    }

    private void loadUserData() {
        String name = sharedPreferences.getString("name", "");
        int age = sharedPreferences.getInt("age", 0);

        nameEditText.setText(name);
        if (age > 0) {
            ageEditText.setText(String.valueOf(age));
        }
    }

    private void saveUserData() {
        String name = nameEditText.getText().toString().trim();
        String ageString = ageEditText.getText().toString().trim();

        if (name.isEmpty() || ageString.isEmpty()) {
            Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        int age = Integer.parseInt(ageString);

        sharedPreferences.edit()
                .putString("name", name)
                .putInt("age", age)
                .apply();

        Toast.makeText(this, "User data saved", Toast.LENGTH_SHORT).show();
    }

    private void showResetConfirmationDialog() {
        new AlertDialog.Builder(this)
                .setTitle(R.string.reset_confirmation_title)
                .setMessage(R.string.reset_confirmation_message)
                .setPositiveButton(R.string.ok, (dialog, which) -> resetAllData())
                .setNegativeButton(R.string.cancel, null)
                .show();
    }

    private void resetAllData() {
        sharedPreferences.edit().clear().apply();
        Toast.makeText(this, R.string.all_data_cleared, Toast.LENGTH_SHORT).show();
        loadUserData(); // Refresh the UI
    }
}
