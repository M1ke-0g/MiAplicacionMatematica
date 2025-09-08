package com.example.miaplicacionmatematica;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.button.MaterialButton;

public class MainActivity extends AppCompatActivity {

    MaterialButton btnGeometria, btnVectores, btnCadenas;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnGeometria = findViewById(R.id.btnGeometria);
        btnVectores = findViewById(R.id.btnVectores);
        btnCadenas = findViewById(R.id.btnCadenas);

        btnGeometria.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, GeometriaActivity.class)));
        btnVectores.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, VectoresActivity.class)));
        btnCadenas.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, CadenaActivity.class)));
    }
}
