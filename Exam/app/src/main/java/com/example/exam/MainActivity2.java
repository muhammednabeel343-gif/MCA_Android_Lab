package com.example.exam;
import android.os.Bundle;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import android.view.View;
import android.widget.*;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

public class MainActivity2 extends AppCompatActivity {

    TextView txt1, txt2;
    CheckBox c1, c2, c3;
    ImageView img1;
    Button btn;
    SQLiteDatabase db;
    String name, email;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main2);
        txt1 = findViewById(R.id.text3);
        txt2 = findViewById(R.id.text2);
        btn = findViewById(R.id.button);
        c1 = findViewById(R.id.check1);
        c2 = findViewById(R.id.check2);
        c3 = findViewById(R.id.check3);
        img1 = findViewById(R.id.imageView);

        db = openOrCreateDatabase("Persondb", MODE_PRIVATE, null);
        Cursor cursor = db.rawQuery("SELECT name, email FROM person", null);
        if (cursor.moveToFirst()) {
            name = cursor.getString(0);
            email = cursor.getString(1);
        }

        c1.setOnCheckedChangeListener((buttonView, isChecked) -> updateInterests());
        c2.setOnCheckedChangeListener((buttonView, isChecked) -> updateInterests());
        c3.setOnCheckedChangeListener((buttonView, isChecked) -> updateInterests());

        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                StringBuilder str = new StringBuilder();
                str.append("Name: ").append(name).append("\n");
                str.append("Email: ").append(email).append("\n\n");
                //str.append("Selected Interests:\n").append(getInterests());

                txt2.setText(str.toString());
                img1.setImageResource(R.drawable.img);
            }
        });
    }
    private void updateInterests() {
        txt1.setText(getInterests());
    }
    private String getInterests() {
        StringBuilder interest = new StringBuilder();

        if (c1.isChecked()) {
            interest.append("Cricket is good for both physical and mental health\n");
        }
        if (c2.isChecked()) {
            interest.append("Football is good for both physical and mental health\n");
        }
        if (c3.isChecked()) {
            interest.append("Music is good for both physical and mental health\n");
        }
        return interest.toString();
    }
}


