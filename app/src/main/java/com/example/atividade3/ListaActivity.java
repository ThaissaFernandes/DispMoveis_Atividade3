package com.example.atividade3;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.example.atividade3.Model.Midia;

public class ListaActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lista);

        TextView tvLista = findViewById(R.id.tvLista);
        Button btnVoltar = findViewById(R.id.btnVoltar);

        StringBuilder lista = new StringBuilder();

        for (Midia m : Banco.listaMidias) {
            lista.append(m.exibirDetalhes()).append("\n\n");
        }

        tvLista.setText(lista.toString());

        btnVoltar.setOnClickListener(v -> {
            finish();
        });
    }
}