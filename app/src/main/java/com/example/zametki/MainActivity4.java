package com.example.zametki;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity4 extends AppCompatActivity {
Button form1;
Button form2;
Button form3;
Button form4;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main4);

        form1 = (Button) findViewById(R.id.form1);
        form1.setOnClickListener(this::onClick);

        form2 = (Button) findViewById(R.id.form2);
        form2.setOnClickListener(this::onClick1);

        form3 = (Button) findViewById(R.id.form3);
        form3.setOnClickListener(this::onClick2);

        form4 = (Button) findViewById(R.id.form4);
        form4.setOnClickListener(this::onClick3);
    }

    public void onClick(View view) {
        Intent form1 = new Intent(MainActivity4.this, MainActivity.class);
        startActivity(form1);
    }
    public void onClick3(View view) {
        Intent form4 = new Intent(MainActivity4.this, MainActivity5.class);
        startActivity(form4);
    }
    public void onClick2(View view) {
        Intent form3 = new Intent(MainActivity4.this, MainActivity3.class);
        startActivity(form3);
    }
    public void onClick1(View view) {
        Intent form2 = new Intent(MainActivity4.this, MainActivity2.class);
        startActivity(form2);
    }
}