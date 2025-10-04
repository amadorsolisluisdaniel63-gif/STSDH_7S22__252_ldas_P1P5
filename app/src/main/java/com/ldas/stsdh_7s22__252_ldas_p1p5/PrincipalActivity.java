package com.ldas.stsdh_7s22__252_ldas_p1p5;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class PrincipalActivity extends AppCompatActivity {
    Button btn1p1;

    TextView txtnombre, txtedad;

    TextView txtNombre, txtEdad, txtCorreo, txtTelefono;


    ActivityResultLauncher<Intent> ActividadResultado = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            result -> {
                if(result.getResultCode() == RESULT_OK && result.getData() != null){

                    String nombre = result.getData().getStringExtra("saludo"); // Nombre
                    String edad = result.getData().getStringExtra("edad_retorno"); // Edad
                    String correo = result.getData().getStringExtra("correo");
                    String telefono = result.getData().getStringExtra("telefono");


                    txtNombre.setText(nombre != null ? nombre : "");
                    txtEdad.setText(edad != null ? edad : "");
                    txtCorreo.setText(correo != null ? correo : "");
                    txtTelefono.setText(telefono != null ? telefono : "");

                    Toast.makeText(this, "Datos confirmados. Bienvenido, "+nombre, Toast.LENGTH_LONG).show();
                } else {
                    Toast.makeText(this, "Se canceló la acción", Toast.LENGTH_SHORT).show();
                }
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_principal);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        txtnombre = findViewById(R.id.txtnombre);
        txtedad = findViewById(R.id.txtedad);
        btn1p1 = findViewById(R.id.btn1p1);


        txtNombre = findViewById(R.id.txtNombre);
        txtEdad = findViewById(R.id.txtEdad);
        txtCorreo = findViewById(R.id.txtCorreo);
        txtTelefono= findViewById(R.id.txtTelefono);


        txtNombre.setText("");
        txtEdad.setText("");
        txtCorreo.setText("");
        txtTelefono.setText("");

        btn1p1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(PrincipalActivity.this, ConfirmaActivity.class);

                intent.putExtra("nombre", txtnombre.getText().toString());
                intent.putExtra("edad", txtedad.getText().toString());
                ActividadResultado.launch(intent);
            }
        });
    }
}