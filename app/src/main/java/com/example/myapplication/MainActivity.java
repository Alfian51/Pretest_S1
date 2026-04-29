package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    TextView tvQuestion;
    RadioGroup rgOptions;
    RadioButton rbOption1, rbOption2, rbOption3, rbOption4;
    Button btnNext;

    String[] questions = {
            "1. Ibu kota Indonesia?",
            "2. Hasil dari 2 + 2?",
            "3. Penemu lampu pijar?",
            "4. Muhammad Farel tinggal dimana?",
            "5. Planet terdekat dengan Matahari?",
            "6. Siapa Kepala sekolah SMKN 2 Surakarta?",
            "7. Berapa tinggi badan Farel?",
            "8. Hasil dari 1 + 1?",
            "9. Apa makanan favorit Fino?",
            "10. Siapa presiden Indonesia ke 7?"
    };

    String[][] options = {
            {"IKN", "Bandung", "Jakarta", "Surakarta"},
            {"3", "4", "5", "6"},
            {"Thomas Edison", "Albert Einstein", "Isaac Newton", "Nikola Tesla"},
            {"Kerten", "Sukoharjo", "Sumber", "Paragon"},
            {"Merkurius", "Venus", "Mars", "Jupiter"},
            {"Pak Qodir", "Pak Sugiarso", "Pak Sugiyono", "Aldo"},
            {"169cm", "198cm", "165cm", "140cm"},
            {"7", "98", "11", "2"},
            {"Mie Ayam", "Sate", "Nasi Goreng", "Sushi"},
            {"Prabowo", "Anies", "SBY", "Jokowi"}
    };

    int[] correctAnswers = {1, 1, 0, 2, 4, 2, 2, 3, 2, 3};
int currentQuestion = 0;
    int score = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvQuestion = findViewById(R.id.tvQuestion);
        rgOptions = findViewById(R.id.rgOptions);
        rbOption1 = findViewById(R.id.opsi1);
        rbOption2 = findViewById(R.id.opsi2);
        rbOption3 = findViewById(R.id.opsi3);
        rbOption4 = findViewById(R.id.opsi4);
        btnNext = findViewById(R.id.BTN);

        loadQuestion();

        RadioButton[] radioButtons = {rbOption1, rbOption2, rbOption3, rbOption4};
        for (RadioButton rb : radioButtons) {
            rb.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    resetOptionColors();
                    rb.setTextColor(Color.BLUE);
                }
            });
        }

        btnNext.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                int selectedId = rgOptions.getCheckedRadioButtonId();
                if (selectedId != -1) {
                    int selectedIndex = -1 ;
                    if (selectedId == R.id.opsi1) selectedIndex = 0;
                    else if (selectedId == R.id.opsi2) selectedIndex = 1;
                    else if (selectedId == R.id.opsi3) selectedIndex = 2;
                    else if (selectedId == R.id.opsi4) selectedIndex = 3;

                    if (selectedIndex == correctAnswers[currentQuestion]) {
                        score++;
                        getSelectedButton(selectedIndex).setTextColor(Color.GREEN);
                    } else {
                        getSelectedButton(selectedIndex).setTextColor(Color.RED);
                        getSelectedButton(correctAnswers[currentQuestion]).setTextColor(Color.GREEN);
                    }

                    new Handler().postDelayed(new Runnable() {
                        @Override
                        public void run() {
                            currentQuestion++;

                            if (currentQuestion < questions.length) {
                                loadQuestion();
                            } else {
                                Intent intent = new Intent(MainActivity.this, SecActivity.class);
                                intent.putExtra("SCORE", score);
                                intent.putExtra("TOTAL", questions.length);
                                startActivity(intent);
                                finish();
                            }
                        }
                    }, 1000);
                }
            }
        });
    }

    private void resetOptionColors() {
        rbOption1.setTextColor(Color.BLACK);
        rbOption2.setTextColor(Color.BLACK);
        rbOption3.setTextColor(Color.BLACK);
        rbOption4.setTextColor(Color.BLACK);
    }

    private void loadQuestion() {
        tvQuestion.setText(questions[currentQuestion]);
        rbOption1.setText("A. " + options[currentQuestion][0]);
        rbOption2.setText("B. " + options[currentQuestion][1]);
        rbOption3.setText("C. " + options[currentQuestion][2]);
        rbOption4.setText("D. " + options[currentQuestion][3]);
        rgOptions.clearCheck();
        resetOptionColors();
    }

    private RadioButton getSelectedButton(int index) {
        switch (index) {
            case 0:
                return rbOption1;
            case 1:
                return rbOption2;
            case 2:
                return rbOption3;
            case 3:
                return rbOption4;
            default:
                return null;
        }
    }
}
