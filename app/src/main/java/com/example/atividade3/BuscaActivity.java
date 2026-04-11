package com.example.atividade3;

import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import com.example.atividade3.Model.Midia;

public class BuscaActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_busca);

        EditText etBusca = findViewById(R.id.etBusca);
        Button btnBuscar = findViewById(R.id.btnBuscar);
        TextView tvResultado = findViewById(R.id.tvResultado);

        btnBuscar.setOnClickListener(v -> {

            String titulo = etBusca.getText().toString();

            for (Midia m : Banco.listaMidias) {
                if (m.getTitulo().equalsIgnoreCase(titulo)) {
                    tvResultado.setText(m.exibirDetalhes());
                    return;
                }
            }

            tvResultado.setText(R.string.midia_nao_foi_encontrada);
        });
        Button btnVoltar = findViewById(R.id.btnVoltar);

        btnVoltar.setOnClickListener(v -> {
            finish();
        });
    }
}