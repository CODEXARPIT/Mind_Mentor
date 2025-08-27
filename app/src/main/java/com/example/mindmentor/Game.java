package com.example.mindmentor;

import android.content.Intent;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Locale;
import java.util.Random;

public class Game extends AppCompatActivity {

    TextView score;
    TextView Life;
    TextView Time;
    TextView question;
    EditText answer;
    Button ok;
    Button next;

    Random random = new Random();
    int number1;
    int number2;
    int userAnswer;
    int realAnswer;
    int userScore = 0;
    int userLife = 3;

    CountDownTimer timer;
    private static final long START_TIMER_IN_MILIS = 20000;
    long time_left_in_milis = START_TIMER_IN_MILIS;

    private int operation;
    private static final int ADDITION = 0;
    private static final int SUBTRACTION = 1;
    private static final int MULTIPLICATION = 2;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game);

        score = findViewById(R.id.textView);
        Life = findViewById(R.id.textViewLife);
        Time = findViewById(R.id.textViewTime);
        question = findViewById(R.id.textViewQuestion);
        answer = findViewById(R.id.editTextAnswer);
        ok = findViewById(R.id.button);
        next = findViewById(R.id.button2);

        // Get the operation from the Intent
        Intent intent = getIntent();
        operation = intent.getIntExtra("operation", ADDITION); // Default to addition

        gameContinue();

        ok.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    userAnswer = Integer.parseInt(answer.getText().toString());
                    pauseTimer();
                    if (userAnswer == realAnswer) {
                        userScore = userScore + 10;
                        score.setText("" + userScore);
                        question.setText("Congratulations, Your answer is correct.");
                    } else {
                        userLife = userLife - 1;
                        Life.setText("" + userLife);
                        question.setText("Sorry, your answer is wrong.");
                    }
                } catch (NumberFormatException e) {
                    Toast.makeText(getApplicationContext(), "Please enter a valid number.", Toast.LENGTH_SHORT).show();
                }
            }
        });

        next.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                answer.setText("");
                resetTimer();

                if (userLife <= 0) {
                    Toast.makeText(getApplicationContext(), "Game Over", Toast.LENGTH_LONG).show();
                    Intent intent = new Intent(Game.this, Result.class);
                    intent.putExtra("score", userScore);
                    startActivity(intent);
                    finish();
                } else {
                    gameContinue();
                }
            }
        });
    }

    public void gameContinue() {
        String questionText = "";

        switch (operation) {
            case ADDITION:
                number1 = random.nextInt(100);
                number2 = random.nextInt(100);
                realAnswer = number1 + number2;
                questionText = number1 + " + " + number2;
                break;
            case SUBTRACTION:
                number1 = random.nextInt(100);
                number2 = random.nextInt(100);
                if (number1 < number2) {
                    int temp = number1;
                    number1 = number2;
                    number2 = temp;
                }
                realAnswer = number1 - number2;
                questionText = number1 + " - " + number2;
                break;
            case MULTIPLICATION:
                number1 = random.nextInt(15);
                number2 = random.nextInt(15);
                realAnswer = number1 * number2;
                questionText = number1 + " * " + number2;
                break;
        }

        question.setText(questionText);
        startTimer();
    }

    public void startTimer() {
        timer = new CountDownTimer(time_left_in_milis, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                time_left_in_milis = millisUntilFinished;
                updateText();
            }

            @Override
            public void onFinish() {
                pauseTimer();
                resetTimer();
                updateText();
                userLife = userLife - 1;
                Life.setText("" + userLife);
                question.setText("Sorry! Time is up!");
            }
        }.start();
    }

    public void updateText() {
        int second = (int) (time_left_in_milis / 1000) % 60;
        String time_left = String.format(Locale.getDefault(), "%02d", second);
        Time.setText(time_left);
    }

    public void pauseTimer() {
        if (timer != null) {
            timer.cancel();
        }
    }

    public void resetTimer() {
        time_left_in_milis = START_TIMER_IN_MILIS;
        updateText();
    }
}
