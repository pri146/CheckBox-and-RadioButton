package com.view.checkboxandradiobutton;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    RadioGroup genderRG;
    CheckBox cricket, football, studying, terms ;
    Button button;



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
        genderRG = findViewById(R.id.gender);
        button = findViewById(R.id.btn);

        cricket = findViewById(R.id.cricket);
        football = findViewById(R.id.football);
        studying = findViewById(R.id.studying);
        terms = findViewById(R.id.terms);

        terms.setOnClickListener((View v)->{
           if (terms.isChecked()){
               button.setEnabled(true);
           }
           else {
               button.setEnabled(false);
           }
        });


             button.setOnClickListener((View v) -> {
                 button.setEnabled(false);
                 StringBuilder message = new StringBuilder();
                 if (cricket.isChecked()) {
                     message.append(cricket.getText().toString());
                 }

                 if (football.isChecked()) {
                     message.append(football.getText().toString());
                 }

                 if (studying.isChecked()) {
                     message.append(studying.getText().toString());
                 }
             RadioButton rb = findViewById(genderRG.getCheckedRadioButtonId());
             message.append(rb.getText().toString());
             Toast.makeText(this, message , Toast.LENGTH_SHORT).show();
             });
    }
}
