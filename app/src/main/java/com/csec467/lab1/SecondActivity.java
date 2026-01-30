package com.csec467.lab1;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class SecondActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_second);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        CharSequence text_message;

        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            text_message = extras.getString("text");
        } else {
            text_message = "No Message :(";
        }

        Button B;
        B = findViewById(R.id.display_msg_button);
        B.setOnClickListener (
                new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        Toast display_msg = Toast.makeText(SecondActivity.this, text_message, Toast.LENGTH_LONG);
                        display_msg.show();
                    }
                }
        );

    }

}