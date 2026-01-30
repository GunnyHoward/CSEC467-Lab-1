package com.csec467.lab1;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Button B;
        B = findViewById(R.id.activity_button);
        B.setOnClickListener (
            new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    EditText E;
                    E = findViewById(R.id.text_box);
                    CharSequence text_message = E.getText().toString();

                    Intent secondActivity = new Intent(MainActivity.this, SecondActivity.class);
                    if (text_message.length() > 0) {
                        secondActivity.putExtra("text", text_message);
                    }
                    startActivity(secondActivity);
                }
            }
        );
    }
}