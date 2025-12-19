package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ResultsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_results);

        // Находим элементы
        TextView resultText = findViewById(R.id.result_text);
        TextView scoreText = findViewById(R.id.score_text);
        Button retryButton = findViewById(R.id.retry_button);
        Button aboutButton = findViewById(R.id.about_button);

        // Устанавливаем текст (для примера)
        resultText.setText("Молодец!!!\nПрава совсем близки!\nПродолжай в том же духе!");
        scoreText.setText("1 из 1 правильных\n(100%)");

        // Кнопка "Пройти еще раз"
        retryButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ResultsActivity.this, QuestionActivity.class);
                startActivity(intent);
                finish();
            }
        });

        // Кнопка "О программе"
        aboutButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ResultsActivity.this, AboutActivity.class);
                startActivity(intent);
                finish();
            }
        });
    }
}