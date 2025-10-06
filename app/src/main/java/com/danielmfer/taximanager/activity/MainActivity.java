package com.danielmfer.taximanager.activity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

import com.danielmfer.taximanager.R;

public class MainActivity extends AppCompatActivity {

    Button btnClientes, btnCoches, btnGastos, btnServicios;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnClientes = findViewById(R.id.btnClientes);
        btnCoches = findViewById(R.id.btnCoches);
        btnGastos = findViewById(R.id.btnGastos);
        btnServicios = findViewById(R.id.btnServicios);

        btnClientes.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, ClientesActivity.class))
        );

        btnCoches.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, CochesActivity.class))
        );

        btnGastos.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, GastosActivity.class))
        );

        btnServicios.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, ServiciosActivity.class))
        );
    }
}
