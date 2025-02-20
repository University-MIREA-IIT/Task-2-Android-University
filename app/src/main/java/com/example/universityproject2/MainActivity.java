package com.example.universityproject2;

import android.os.Bundle;

import android.util.Log;
import android.view.View;
import android.widget.Toast;
import android.widget.Button;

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

        Log.i("IKBO-60-23", "Create APP");
        Button go_next_button = findViewById(R.id.go_next_button);
        go_next_button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(getApplicationContext(), "Button pressed!", Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.i("IKBO-60-23", "Resume APP");
    }

    @Override
    protected void onStart() {
        super.onStart();
        Log.i("IKBO-60-23", "Start APP");
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.i("IKBO-60-23", "Stop APP");
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.i("IKBO-60-23", "Pause APP");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.i("IKBO-60-23", "Destroy APP");
    }

    public void onClickNextButton(View view) {

    }
}