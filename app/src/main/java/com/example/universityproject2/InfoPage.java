package com.example.universityproject2;

import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class InfoPage extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_info_page);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Bundle arguments = getIntent().getExtras();
        if (arguments != null) {
            String name = arguments.get("name").toString();
            String group = arguments.get("group").toString();
            String age = arguments.get("age").toString();
            String markOnExam = arguments.get("markOnExam").toString();;

            TextView outputName = findViewById(R.id.outputName);
            TextView outputGroup = findViewById(R.id.outputGroup);
            TextView outputAge = findViewById(R.id.outputAge);
            TextView outputMarkOnExam = findViewById(R.id.outputMarkOnExam);

            outputName.setText(String.format("Name: %s", name));
            outputGroup.setText(String.format("Group: %s", group));
            outputAge.setText(String.format("Age: %s", age));
            outputMarkOnExam.setText(String.format("Mark on exam: %s", markOnExam));
        }
    }
}