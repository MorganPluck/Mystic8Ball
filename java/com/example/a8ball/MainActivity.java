package com.example.a8ball;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.os.Handler;
import android.widget.Toast;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private String[] answers;
    private EditText questionInput;
    private Button askButton;
    private Button quitButton;
    private TextView answerText;
    private View eightBallView;
    private Random random = new Random();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize views
        questionInput = findViewById(R.id.question_input);
        askButton = findViewById(R.id.ask_button);
        answerText = findViewById(R.id.answer_text);
        eightBallView = findViewById(R.id.eight_ball_view);
        quitButton = findViewById(R.id.quit_button);

        // Get answers from resources
        answers = getResources().getStringArray(R.array.fortune_answers);

        // Set up ask button
        askButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String question = questionInput.getText().toString().trim();

                if (question.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Please enter a question!", Toast.LENGTH_SHORT).show();
                } else {
                    // Animate 8-ball and show answer
                    animateEightBall(question);
                }
            }
        });

        // Set up quit button
        quitButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }

    private void animateEightBall(final String question) {
        // Reset answer text
        answerText.setText("");
        answerText.setVisibility(View.INVISIBLE);

        // Toast to show selected question
        Toast.makeText(this, "\"" + question + "\"", Toast.LENGTH_SHORT).show();

        // Create shake animation
        ObjectAnimator rotateLeft = ObjectAnimator.ofFloat(eightBallView, "rotation", 0f, -15f);
        rotateLeft.setDuration(150);

        ObjectAnimator rotateRight = ObjectAnimator.ofFloat(eightBallView, "rotation", -15f, 15f);
        rotateRight.setDuration(300);

        ObjectAnimator rotateCenter = ObjectAnimator.ofFloat(eightBallView, "rotation", 15f, 0f);
        rotateCenter.setDuration(150);

        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(rotateLeft, rotateRight, rotateCenter);
        animatorSet.start();

        // Show answer after a short delay
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                String randomAnswer = getRandomAnswer();
                answerText.setText(randomAnswer);

                // Fade in animation for answer
                answerText.setAlpha(0f);
                answerText.setVisibility(View.VISIBLE);
                answerText.animate()
                        .alpha(1f)
                        .setDuration(500)
                        .start();

                // Clear the input field after showing answer
                questionInput.setText("");
            }
        }, 600);
    }

    private String getRandomAnswer() {
        int randomIndex = random.nextInt(answers.length);
        return answers[randomIndex];
    }
}