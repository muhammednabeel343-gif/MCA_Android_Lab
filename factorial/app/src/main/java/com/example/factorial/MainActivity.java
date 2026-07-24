package com.example.factorial;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText etNumber;
    Button btnCalculate;
    TextView tvResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etNumber = findViewById(R.id.etNumber);
        btnCalculate = findViewById(R.id.btnCalculate);
        tvResult = findViewById(R.id.tvResult);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                String input = etNumber.getText().toString().trim();

                if (input.isEmpty()) {
                    Toast.makeText(MainActivity.this,
                            "Please enter a number",
                            Toast.LENGTH_SHORT).show();
                    return;
                }

                int n = Integer.parseInt(input);

                long factorial = 1;

                for (int i = 1; i <= n; i++) {
                    factorial *= i;
                }

                tvResult.setText("Factorial of " + n + " = " + factorial);
            }
        });
    }
}