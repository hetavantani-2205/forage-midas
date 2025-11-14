package com.example.carpedia;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class QuizActivity extends AppCompatActivity {

    TextView questionText, scoreText;
    RadioGroup optionsGroup;
    RadioButton option1, option2, option3, option4;
    Button nextButton, restartButton, btnBack;

    int currentQuestionIndex = 0;
    int score = 0;

    String[] questions = {
            "Which car was known as the 'King of Indian Roads'?",
            "Which company made the iconic Tata Sumo?",
            "Maruti 800 was launched in which year?",
            "Which was India’s first convertible sports car?",
            "The Contessa was produced by which company?",
            "Which Indian SUV was popularly used by the Indian Army?",
            "Which car was the first to feature power steering in India?",
            "Which company launched the Premier Padmini?",
            "Which Tata car was based on the Sierra design?",
            "Which was India’s first electric car?"
    };

    String[][] options = {
            {"Maruti 800", "Hindustan Ambassador", "Tata Sumo", "Mahindra Jeep"},
            {"Mahindra", "Hindustan Motors", "Tata Motors", "Maruti"},
            {"1983", "1990", "1975", "1988"},
            {"San Storm", "Tata Safari", "Maruti Zen", "Premier Padmini"},
            {"Premier Automobiles", "Hindustan Motors", "Tata Motors", "Maruti Suzuki"},
            {"Mahindra Jeep", "Tata Sumo", "Gypsy", "Force Gurkha"},
            {"Maruti Zen", "Tata Safari", "Contessa", "Ambassador"},
            {"Fiat India", "Premier Automobiles", "Hindustan Motors", "Mahindra"},
            {"Tata Estate", "Tata Indigo", "Tata Hexa", "Tata Nexon"},
            {"Mahindra e2o", "Reva", "Tata Nano", "MG ZS EV"}
    };

    int[] correctAnswers = {1, 2, 0, 0, 1, 2, 2, 1, 0, 1};


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz);

        questionText = findViewById(R.id.questionText);
        scoreText = findViewById(R.id.scoreText);
        optionsGroup = findViewById(R.id.optionsGroup);
        option1 = findViewById(R.id.option1);
        option2 = findViewById(R.id.option2);
        option3 = findViewById(R.id.option3);
        option4 = findViewById(R.id.option4);
        nextButton = findViewById(R.id.nextButton);
        btnBack = findViewById(R.id.btnBack);


        btnBack.setOnClickListener(v -> finish());


        restartButton = new Button(this);
        restartButton.setText("Restart Quiz");
        restartButton.setBackgroundColor(getResources().getColor(android.R.color.holo_orange_dark));
        restartButton.setTextColor(getResources().getColor(android.R.color.white));
        restartButton.setVisibility(View.GONE);
        ((ViewGroup) findViewById(android.R.id.content)).addView(restartButton);

        loadQuestion();

        nextButton.setOnClickListener(v -> {
            int selectedId = optionsGroup.getCheckedRadioButtonId();

            if (selectedId == -1) {
                Toast.makeText(QuizActivity.this, "Please select an answer!", Toast.LENGTH_SHORT).show();
                return;
            }

            int selectedIndex = optionsGroup.indexOfChild(findViewById(selectedId));

            if (selectedIndex == correctAnswers[currentQuestionIndex]) {
                score++;
                Toast.makeText(QuizActivity.this, "✅ Correct!", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(QuizActivity.this, "❌ Wrong!", Toast.LENGTH_SHORT).show();
            }

            currentQuestionIndex++;

            if (currentQuestionIndex < questions.length) {
                loadQuestion();
            } else {
                showFinalScore();
            }
        });

        restartButton.setOnClickListener(v -> restartQuiz());
    }

    private void loadQuestion() {
        optionsGroup.clearCheck();
        questionText.setText(questions[currentQuestionIndex]);
        option1.setText(options[currentQuestionIndex][0]);
        option2.setText(options[currentQuestionIndex][1]);
        option3.setText(options[currentQuestionIndex][2]);
        option4.setText(options[currentQuestionIndex][3]);
        scoreText.setText("Score: " + score);
    }

    private void showFinalScore() {
        questionText.setText("🎉 Quiz Over!");
        scoreText.setText("Your Final Score: " + score + "/" + questions.length);
        optionsGroup.setVisibility(View.GONE);
        nextButton.setVisibility(View.GONE);
        restartButton.setVisibility(View.VISIBLE);
    }

    private void restartQuiz() {
        currentQuestionIndex = 0;
        score = 0;
        optionsGroup.setVisibility(View.VISIBLE);
        nextButton.setVisibility(View.VISIBLE);
        restartButton.setVisibility(View.GONE);
        loadQuestion();
    }
}
