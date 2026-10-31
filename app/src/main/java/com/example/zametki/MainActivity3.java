package com.example.zametki;

import android.content.Intent;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import android.view.View;
import android.widget.Button;

public class MainActivity3 extends AppCompatActivity implements View.OnClickListener {
Button dalee;
Button nazad;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main3);
        dalee=(Button)  findViewById(R.id.dalee);
        dalee.setOnClickListener(this);
        nazad=(Button) findViewById(R.id.nazad);
        nazad.setOnClickListener(this::onClick1);
    }

    @Override
    public void onClick(View view) {
        Intent dalee1 = new Intent(MainActivity3.this, MainActivity4.class);
        startActivity(dalee1);
    }

    public void onClick1(View view) {
        Intent nazad = new Intent(MainActivity3.this, MainActivity2.class);
        startActivity(nazad);
    }
}