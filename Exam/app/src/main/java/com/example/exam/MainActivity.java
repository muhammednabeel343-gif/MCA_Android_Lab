package com.example.exam;

import android.os.Bundle;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import android.content.ContentValues;
import android.view.View;
import android.database.sqlite.SQLiteDatabase;
import android.content.Intent;

public class MainActivity extends AppCompatActivity {

    EditText edt1, edt2;
    Button btn;
    SQLiteDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        edt1 = findViewById(R.id.edit1);
        edt2 = findViewById(R.id.edit2);
        btn = findViewById(R.id.button);
        db = openOrCreateDatabase("Persondb", MODE_PRIVATE, null);
        db.execSQL(
                "CREATE TABLE IF NOT EXISTS person (" +
                        "name VARCHAR(50), " +
                        "email VARCHAR(50))"
        );

        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String name = edt1.getText().toString().trim();
                String email = edt2.getText().toString().trim();
                if (name.isEmpty() || email.isEmpty()) {
                    Toast.makeText(MainActivity.this,
                            "Please enter the required fields",
                            Toast.LENGTH_LONG).show();
                } else {
                    ContentValues cv = new ContentValues();
                    cv.put("name", name);
                    cv.put("email", email);
                    db.insert("person", null, cv);
                    Toast.makeText(MainActivity.this,"Data saved",Toast.LENGTH_LONG).show();
                    Intent intent = new Intent(MainActivity.this, MainActivity2.class);
                    intent.putExtra("name", name);
                    intent.putExtra("email", email);
                    startActivity(intent);
                }
            }
        });
    }
}
