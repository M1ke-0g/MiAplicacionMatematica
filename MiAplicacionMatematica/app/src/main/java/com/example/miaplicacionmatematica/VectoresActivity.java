package com.example.miaplicacionmatematica;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.button.MaterialButton;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class VectoresActivity extends AppCompatActivity {

    EditText edtVector;
    TextView tvResultadoVector;
    MaterialButton btnOrdenar, btnPromedio, btnMayorMenor, btnInvertir;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_vectores);

        edtVector = findViewById(R.id.edtVector);
        tvResultadoVector = findViewById(R.id.tvResultadoVector);
        btnOrdenar = findViewById(R.id.btnOrdenar);
        btnPromedio = findViewById(R.id.btnPromedio);
        btnMayorMenor = findViewById(R.id.btnMayorMenor);
        btnInvertir = findViewById(R.id.btnInvertir);

        btnOrdenar.setOnClickListener(v -> ordenarVector());
        btnPromedio.setOnClickListener(v -> calcularPromedio());
        btnMayorMenor.setOnClickListener(v -> mostrarMayorMenor());
        btnInvertir.setOnClickListener(v -> invertirVector());
    }

    private int[] obtenerVector() {
        try {
            String texto = edtVector.getText().toString().trim();
            String[] numeros = texto.split(",");
            int[] vector = new int[numeros.length];
            for (int i = 0; i < numeros.length; i++) {
                vector[i] = Integer.parseInt(numeros[i].trim());
            }
            return vector;
        } catch (Exception e) {
            tvResultadoVector.setText("Error: revisa los números ingresados");
            return null;
        }
    }

    private void ordenarVector() {
        int[] vector = obtenerVector();
        if (vector != null) {
            Arrays.sort(vector);
            tvResultadoVector.setText("Vector ordenado: " + Arrays.toString(vector));
        }
    }

    private void calcularPromedio() {
        int[] vector = obtenerVector();
        if (vector != null) {
            double suma = 0;
            for (int n : vector) suma += n;
            double promedio = suma / vector.length;
            tvResultadoVector.setText("Promedio: " + promedio);
        }
    }

    private void mostrarMayorMenor() {
        int[] vector = obtenerVector();
        if (vector != null) {
            int mayor = Arrays.stream(vector).max().getAsInt();
            int menor = Arrays.stream(vector).min().getAsInt();
            tvResultadoVector.setText("Mayor: " + mayor + "\nMenor: " + menor);
        }
    }

    private void invertirVector() {
        int[] vector = obtenerVector();
        if (vector != null) {
            List<Integer> lista = Arrays.stream(vector).boxed().collect(Collectors.toList());
            Collections.reverse(lista);
            tvResultadoVector.setText("Vector invertido: " + lista);
        }
    }
}
