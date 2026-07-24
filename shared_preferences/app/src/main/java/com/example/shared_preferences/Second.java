package com.example.shared_preferences;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class Second extends AppCompatActivity {

    EditText etCity, etState;
    RadioGroup rgGender;
    RadioButton rbMale, rbFemale;
    Spinner spCourse;
    Button btnPrevious, btnNext;

    SharedPreferences sp;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_second);

        etCity = findViewById(R.id.etCity);
        etState = findViewById(R.id.etState);

        rgGender = findViewById(R.id.rgGender);
        rbMale = findViewById(R.id.rbMale);
        rbFemale = findViewById(R.id.rbFemale);

        spCourse = findViewById(R.id.spCourse);

        btnPrevious = findViewById(R.id.btnPrevious);
        btnNext = findViewById(R.id.btnNext2);

        sp = getSharedPreferences("StudentData", MODE_PRIVATE);

        String[] courses = {
                "MCA",
                "BCA",
                "B.Tech",
                "M.Tech",
                "MBA"
        };

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                courses
        );

        spCourse.setAdapter(adapter);

        etCity.setText(sp.getString("city",""));
        etState.setText(sp.getString("state",""));

        String gender = sp.getString("gender","");

        if(gender.equals("Male"))
            rbMale.setChecked(true);
        else if(gender.equals("Female"))
            rbFemale.setChecked(true);

        String savedCourse = sp.getString("course","");
        for(int i=0;i<courses.length;i++){
            if(courses[i].equals(savedCourse)){
                spCourse.setSelection(i);
                break;
            }
        }

        btnPrevious.setOnClickListener(v ->
                finish()
        );

        btnNext.setOnClickListener(v -> {

            SharedPreferences.Editor editor = sp.edit();

            editor.putString("city",etCity.getText().toString());
            editor.putString("state",etState.getText().toString());

            if(rbMale.isChecked())
                editor.putString("gender","Male");
            else
                editor.putString("gender","Female");

            editor.putString("course",
                    spCourse.getSelectedItem().toString());

            editor.apply();

            startActivity(new Intent(
                    Second.this,
                    Third.class
            ));

        });

    }
}