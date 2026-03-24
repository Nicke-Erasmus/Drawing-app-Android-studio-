package com.example.drawingapp;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private MyDrawingView drawingView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        drawingView = findViewById(R.id.MyDrawingView);

        Button btnRed = findViewById(R.id.btnRed);
        Button btnBlue = findViewById(R.id.btnBlue);
        Button btnGreen = findViewById(R.id.btnGreen);
        Button btnClear = findViewById(R.id.btnClear);

        btnRed.setOnClickListener(v -> drawingView.setPaintColor(Color.RED));
        btnBlue.setOnClickListener(v -> drawingView.setPaintColor(Color.BLUE));
        btnGreen.setOnClickListener(v -> drawingView.setPaintColor(Color.GREEN));

        btnClear.setOnClickListener(v -> drawingView.clearCanvas());
    }
}