package com.ldas.stsdh_7s22__252_ldas_p1p5;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ConfirmaActivity extends AppCompatActivity {
    Button btn1p2, btn2p2;
    TextView txtcorreo;
    TextView txttelefono;


    TextView txtMostrarNombre, txtMostrarEdad;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_confirma);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        btn1p2 = findViewById(R.id.btn1p2);
        btn2p2 = findViewById(R.id.btn2p2);
        txtcorreo = findViewById(R.id.txtcorreo);
        txttelefono = findViewById(R.id.txttelefono);




        Bundle datos = getIntent().getExtras();
        String nombre = datos != null ? datos.getString("nombre", "") : "";
        String edad = datos != null ? datos.getString("edad", "") : "";



        btn1p2.setOnClickListener(v -> {
            Intent intentDeRetorno = new Intent();

            intentDeRetorno.putExtra("saludo", nombre); // Nombre (como saludo)
            intentDeRetorno.putExtra("edad_retorno", edad); // Edad
            intentDeRetorno.putExtra("correo", txtcorreo.getText().toString());
            intentDeRetorno.putExtra("telefono", txttelefono.getText().toString());

            setResult(RESULT_OK, intentDeRetorno);
            finish();
        });

        btn2p2.setOnClickListener(v -> {
            setResult(RESULT_CANCELED);
            finish();
        });
    }
}