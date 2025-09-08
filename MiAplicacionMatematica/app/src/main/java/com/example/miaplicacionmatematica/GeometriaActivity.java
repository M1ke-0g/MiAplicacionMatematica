package com.example.miaplicacionmatematica;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.button.MaterialButton;

public class GeometriaActivity extends AppCompatActivity {

    EditText edtX1, edtY1, edtX2, edtY2;
    TextView tvResultado;
    MaterialButton btnPendiente, btnPuntoMedio, btnCuadrante, btnDistanciaOrigen;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_geometria);

        edtX1 = findViewById(R.id.edtX1);
        edtY1 = findViewById(R.id.edtY1);
        edtX2 = findViewById(R.id.edtX2);
        edtY2 = findViewById(R.id.edtY2);
        tvResultado = findViewById(R.id.tvResultado);

        btnPendiente = findViewById(R.id.btnPendiente);
        btnPuntoMedio = findViewById(R.id.btnPuntoMedio);
        btnCuadrante = findViewById(R.id.btnCuadrante);
        btnDistanciaOrigen = findViewById(R.id.btnDistanciaOrigen);

        btnPendiente.setOnClickListener(v -> calcularPendiente());
        btnPuntoMedio.setOnClickListener(v -> calcularPuntoMedio());
        btnCuadrante.setOnClickListener(v -> calcularCuadrante());
        btnDistanciaOrigen.setOnClickListener(v -> calcularDistanciaOrigen());
    }

    private void calcularPendiente() {
        try {
            double x1 = Double.parseDouble(edtX1.getText().toString());
            double y1 = Double.parseDouble(edtY1.getText().toString());
            double x2 = Double.parseDouble(edtX2.getText().toString());
            double y2 = Double.parseDouble(edtY2.getText().toString());
            double pendiente = (y2 - y1)/(x2 - x1);
            tvResultado.setText("Pendiente: " + pendiente);
        } catch (Exception e) {
            tvResultado.setText("Error: revisa los valores ingresados");
        }
    }

    private void calcularPuntoMedio() {
        try {
            double x1 = Double.parseDouble(edtX1.getText().toString());
            double y1 = Double.parseDouble(edtY1.getText().toString());
            double x2 = Double.parseDouble(edtX2.getText().toString());
            double y2 = Double.parseDouble(edtY2.getText().toString());
            double xm = (x1 + x2)/2;
            double ym = (y1 + y2)/2;
            tvResultado.setText("Punto Medio: (" + xm + ", " + ym + ")");
        } catch (Exception e) {
            tvResultado.setText("Error: revisa los valores ingresados");
        }
    }

    private void calcularCuadrante() {
        try {
            double x1 = Double.parseDouble(edtX1.getText().toString());
            double y1 = Double.parseDouble(edtY1.getText().toString());
            double x2 = Double.parseDouble(edtX2.getText().toString());
            double y2 = Double.parseDouble(edtY2.getText().toString());

            String q1 = cuadrante(x1, y1);
            String q2 = cuadrante(x2, y2);

            tvResultado.setText("Cuadrantes:\nP1: " + q1 + "\nP2: " + q2);
        } catch (Exception e) {
            tvResultado.setText("Error: revisa los valores ingresados");
        }
    }

    private String cuadrante(double x, double y) {
        if(x>0 && y>0) return "I";
        else if(x<0 && y>0) return "II";
        else if(x<0 && y<0) return "III";
        else if(x>0 && y<0) return "IV";
        else if(x==0 && y!=0) return "Eje Y";
        else if(y==0 && x!=0) return "Eje X";
        else return "Origen";
    }

    private void calcularDistanciaOrigen() {
        try {
            double x1 = Double.parseDouble(edtX1.getText().toString());
            double y1 = Double.parseDouble(edtY1.getText().toString());
            double x2 = Double.parseDouble(edtX2.getText().toString());
            double y2 = Double.parseDouble(edtY2.getText().toString());

            double d1 = Math.sqrt(x1*x1 + y1*y1);
            double d2 = Math.sqrt(x2*x2 + y2*y2);

            tvResultado.setText("Distancia al origen:\nP1: " + d1 + "\nP2: " + d2);
        } catch (Exception e) {
            tvResultado.setText("Error: revisa los valores ingresados");
        }
    }
}
