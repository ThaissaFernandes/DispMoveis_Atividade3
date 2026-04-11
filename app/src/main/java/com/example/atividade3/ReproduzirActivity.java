package com.example.atividade3;

import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import com.example.atividade3.Model.Midia;

public class ReproduzirActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reproduzir);

        EditText etTitulo = findViewById(R.id.etTitulo);
        Button btnReproduzir = findViewById(R.id.btnReproduzir);

        btnReproduzir.setOnClickListener(v -> {

            String titulo = etTitulo.getText().toString();

            for (Midia m : Banco.listaMidias) {
                if (m.getTitulo().equalsIgnoreCase(titulo)) {
                    Toast.makeText(this, m.reproduzir(), Toast.LENGTH_LONG).show();
                    return;
                }
            }

            Toast.makeText(this, "Mídia não encontrada", Toast.LENGTH_SHORT).show();
        });
        Button btnVoltar = findViewById(R.id.btnVoltar);

        btnVoltar.setOnClickListener(v -> {
            finish();
        });
    }
}