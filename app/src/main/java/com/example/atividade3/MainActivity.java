package com.example.atividade3;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button btnCadastrar, btnListar, btnBuscar, btnReproduzir, btnSair;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnCadastrar = findViewById(R.id.btnCadastrar);
        btnListar = findViewById(R.id.btnListar);
        btnBuscar = findViewById(R.id.btnBuscar);
        btnReproduzir = findViewById(R.id.btnReproduzir);

        btnCadastrar.setOnClickListener(v ->
                startActivity(new Intent(this, CadastroActivity.class)));

        btnListar.setOnClickListener(v ->
                startActivity(new Intent(this, ListaActivity.class)));

        btnBuscar.setOnClickListener(v ->
                startActivity(new Intent(this, BuscaActivity.class)));

        btnReproduzir.setOnClickListener(v ->
                startActivity(new Intent(this, ReproduzirActivity.class)));

        btnSair.setOnClickListener(v -> finish());
    }
}