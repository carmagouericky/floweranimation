package com.example.floweranimation;

import android.os.Bundle;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private TextView messageTextView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        messageTextView = findViewById(R.id.messageTextView);

        // Animate the message to fade in and move up
        messageTextView.animate()
                .alpha(1)
                .translationY(-200)
                .setDuration(3000)
                .start();
    }
}
