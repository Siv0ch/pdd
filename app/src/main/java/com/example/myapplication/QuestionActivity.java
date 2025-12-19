package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class QuestionActivity extends AppCompatActivity {

    private Button button1, button2, button3, button4;
    private TextView notificationText;
    private Handler handler = new Handler();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_question);

        // Инициализация
        button1 = findViewById(R.id.button1);
        button2 = findViewById(R.id.button2);
        button3 = findViewById(R.id.button3);
        button4 = findViewById(R.id.button4);
        notificationText = findViewById(R.id.textView4);

        // Установка обработчиков
        button1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                handleWrongAnswer(button1);
            }
        });

        button2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                handleWrongAnswer(button2);
            }
        });

        button3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                handleCorrectAnswer(button3);
            }
        });

        button4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                handleWrongAnswer(button4);
            }
        });
    }

    private void handleWrongAnswer(Button wrongButton) {
        // Отключаем все кнопки
        disableAllButtons();

        // Меняем цвет на красный
        wrongButton.setBackgroundColor(0xFFFF0000); // Красный
        wrongButton.setTextColor(0xFFFFFFFF); // Белый текст

        // Показываем уведомление
        notificationText.setVisibility(View.VISIBLE);

        // Через 2 секунды возвращаемся на стартовый экран
        handler.postDelayed(new Runnable() {
            @Override
            public void run() {
                Intent intent = new Intent(QuestionActivity.this, StartActivity.class);
                startActivity(intent);
                finish();
            }
        }, 2000);
    }

    private void handleCorrectAnswer(Button correctButton) {
        // Отключаем все кнопки
        disableAllButtons();

        // Меняем цвет на зеленый
        correctButton.setBackgroundColor(0xFF4CAF50); // Зеленый
        correctButton.setTextColor(0xFFFFFFFF); // Белый текст

        // Показываем уведомление
        notificationText.setText("Правильно!");
        notificationText.setTextColor(0xFF4CAF50);
        notificationText.setVisibility(View.VISIBLE);

        // Через 2 секунды переходим на экран результатов
        handler.postDelayed(new Runnable() {
            @Override
            public void run() {
                Intent intent = new Intent(QuestionActivity.this, ResultsActivity.class);
                startActivity(intent);
                finish();
            }
        }, 2000);
    }

    private void disableAllButtons() {
        button1.setEnabled(false);
        button2.setEnabled(false);
        button3.setEnabled(false);
        button4.setEnabled(false);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        handler.removeCallbacksAndMessages(null);
    }
}