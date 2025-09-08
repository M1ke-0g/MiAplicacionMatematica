package com.example.miaplicacionmatematica;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.button.MaterialButton;

public class CadenaActivity extends AppCompatActivity {

    EditText edtCadena;
    TextView tvResultadoCadena;
    MaterialButton btnMayusMinus, btnContarVocales, btnEliminarVocales, btnContarPalabras;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cadena);

        edtCadena = findViewById(R.id.edtCadena);
        tvResultadoCadena = findViewById(R.id.tvResultadoCadena);
        btnMayusMinus = findViewById(R.id.btnMayusMinus);
        btnContarVocales = findViewById(R.id.btnContarVocales);
        btnEliminarVocales = findViewById(R.id.btnEliminarVocales);
        btnContarPalabras = findViewById(R.id.btnContarPalabras);

        btnMayusMinus.setOnClickListener(v -> convertirMayusMinus());
        btnContarVocales.setOnClickListener(v -> contarVocalesConsonantes());
        btnEliminarVocales.setOnClickListener(v -> eliminarVocales());
        btnContarPalabras.setOnClickListener(v -> contarPalabras());
    }

    private void convertirMayusMinus() {
        String texto = edtCadena.getText().toString();
        if (!texto.equals(texto.toUpperCase())) {
            tvResultadoCadena.setText(texto.toUpperCase());
        } else {
            tvResultadoCadena.setText(texto.toLowerCase());
        }
    }

    private void contarVocalesConsonantes() {
        String texto = edtCadena.getText().toString().toLowerCase();
        int vocales = 0, consonantes = 0;
        for (char c : texto.toCharArray()) {
            if (c >= 'a' && c <= 'z') {
                if ("aeiou".indexOf(c) != -1) vocales++;
                else consonantes++;
            }
        }
        tvResultadoCadena.setText("Vocales: " + vocales + "\nConsonantes: " + consonantes);
    }

    private void eliminarVocales() {
        String texto = edtCadena.getText().toString();
        texto = texto.replaceAll("(?i)[aeiou]", "");
        tvResultadoCadena.setText(texto);
    }

    private void contarPalabras() {
        String texto = edtCadena.getText().toString().trim();
        if (texto.isEmpty()) tvResultadoCadena.setText("Número de palabras: 0");
        else {
            String[] palabras = texto.split("\\s+");
            tvResultadoCadena.setText("Número de palabras: " + palabras.length);
        }
    }
}
