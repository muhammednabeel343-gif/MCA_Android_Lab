package com.example.shared_preferences;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText etName, etAge, etEmail, etPhone;
    Button btnNext;

    SharedPreferences sp;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        etName = findViewById(R.id.etName);
        etAge = findViewById(R.id.etAge);
        etEmail = findViewById(R.id.etEmail);
        etPhone = findViewById(R.id.etPhone);

        btnNext = findViewById(R.id.btnNext);

        sp = getSharedPreferences("StudentData", MODE_PRIVATE);

        etName.setText(sp.getString("name",""));
        etAge.setText(sp.getString("age",""));
        etEmail.setText(sp.getString("email",""));
        etPhone.setText(sp.getString("phone",""));

        btnNext.setOnClickListener(v -> {

            SharedPreferences.Editor editor = sp.edit();

            editor.putString("name",etName.getText().toString());
            editor.putString("age",etAge.getText().toString());
            editor.putString("email",etEmail.getText().toString());
            editor.putString("phone",etPhone.getText().toString());

            editor.apply();

            startActivity(new Intent(MainActivity.this,Second.class));

        });

    }
}