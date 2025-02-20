package com.example.universityproject2;

import android.content.Intent;
import android.os.Bundle;

import android.util.Log;
import android.view.View;
import android.widget.EditText;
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
            public void onClick(View view) {
                onClickNextButton(view);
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
        EditText nameInput = findViewById(R.id.nameInput);
        EditText groupInput = findViewById(R.id.groupInput);
        EditText ageInput = findViewById(R.id.ageInput);
        EditText markOnExamInput = findViewById(R.id.markOnExamInput);

        String name = nameInput.getText().toString();
        String group = groupInput.getText().toString();
        int age = Integer.parseInt(ageInput.getText().toString());
        int markOnExam = Integer.parseInt(markOnExamInput.getText().toString());

        Intent intent = new Intent(this, InfoPage.class);
        intent.putExtra("name", name);
        intent.putExtra("group", group);
        intent.putExtra("age", age);
        intent.putExtra("markOnExam", markOnExam);

        startActivity(intent);
    }
}