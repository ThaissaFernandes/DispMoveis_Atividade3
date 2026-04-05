package com.example.atividade3;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.example.atividade3.Model.Midia;

public class ListaActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lista);

        TextView tvLista = findViewById(R.id.tvLista);

        StringBuilder lista = new StringBuilder();

        for (Midia m : Banco.listaMidias) {
            lista.append(m.exibirDetalhes()).append("\n\n");
        }

        tvLista.setText(lista.toString());
    }
}