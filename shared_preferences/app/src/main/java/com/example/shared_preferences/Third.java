package com.example.shared_preferences;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class Third extends AppCompatActivity {

    TextView tvDetails;
    Button btnPrevious, btnClear, btnExit;

    SharedPreferences sp;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_third);

        tvDetails = findViewById(R.id.tvDetails);

        btnPrevious = findViewById(R.id.btnPrevious3);
        btnClear = findViewById(R.id.btnClear);
        btnExit = findViewById(R.id.btnExit);

        sp = getSharedPreferences("StudentData", MODE_PRIVATE);

        String details =
                "WELCOME!\n\n" +
                        "Name : " + sp.getString("name","") + "\n\n" +
                        "Age : " + sp.getString("age","") + "\n\n" +
                        "Email : " + sp.getString("email","") + "\n\n" +
                        "Phone : " + sp.getString("phone","") + "\n\n" +
                        "City : " + sp.getString("city","") + "\n\n" +
                        "State : " + sp.getString("state","") + "\n\n" +
                        "Gender : " + sp.getString("gender","") + "\n\n" +
                        "Course : " + sp.getString("course","");

        tvDetails.setText(details);

        btnPrevious.setOnClickListener(v -> finish());

        btnClear.setOnClickListener(v -> {

            SharedPreferences.Editor editor = sp.edit();
            editor.clear();
            editor.apply();

            startActivity(new Intent(Third.this, MainActivity.class));
            finish();

        });

        btnExit.setOnClickListener(v -> finishAffinity());

    }
}