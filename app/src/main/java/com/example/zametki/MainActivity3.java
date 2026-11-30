package com.example.zametki;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity3 extends AppCompatActivity implements View.OnClickListener {
    Button nextes;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main3);
        nextes = (Button) findViewById(R.id.nextes);
        nextes.setOnClickListener(this);
    }
    @Override
    public void onClick(View view) {
        Intent p = new Intent(MainActivity3.this, MainActivity4.class);
        startActivity(p);
    }
}