package com.example.myapplication;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class AboutActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_about);

        Button exitButton = findViewById(R.id.exit_button);
        exitButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Показываем диалог подтверждения выхода
                new AlertDialog.Builder(AboutActivity.this)
                        .setTitle("Выход")
                        .setMessage("Вы уверены, что хотите выйти из приложения?")
                        .setPositiveButton("Да", new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                // Закрываем все активности и выходим из приложения
                                finishAffinity();
                            }
                        })
                        .setNegativeButton("Нет", null)
                        .show();
            }
        });
    }

    @Override
    public void onBackPressed() {
        // При нажатии кнопки "Назад" возвращаемся на экран результатов
        Intent intent = new Intent(this, ResultsActivity.class);
        startActivity(intent);
        finish();
    }
}