package com.example.atividade3;

import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

import com.example.atividade3.Model.Musica;
import com.example.atividade3.Model.Podcast;
import com.example.atividade3.Model.Video;

public class CadastroActivity extends AppCompatActivity {

    Spinner spTipo;
    EditText etTitulo, etAno, etExtra1, etExtra2;
    Button btnSalvar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cadastro);

        etTitulo = findViewById(R.id.etTitulo);
        etAno = findViewById(R.id.etAno);
        etExtra1 = findViewById(R.id.etExtra1);
        etExtra2 = findViewById(R.id.etExtra2);
        spTipo = findViewById(R.id.spTipo);
        btnSalvar = findViewById(R.id.btnSalvar);

        String[] tipos = {"Música", "Vídeo", "Podcast"};

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                tipos
        );

        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spTipo.setAdapter(adapter);

        spTipo.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int pos, long id) {

                if (pos == 0) {
                    etExtra1.setHint("Artista");
                    etExtra2.setHint("Álbum");
                } else if (pos == 1) {
                    etExtra1.setHint("Diretor");
                    etExtra2.setHint("Duração (min)");
                } else {
                    etExtra1.setHint("Anfitrião");
                    etExtra2.setHint("Episódio");
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });

        btnSalvar.setOnClickListener(v -> {

            String titulo = etTitulo.getText().toString();
            int ano = Integer.parseInt(etAno.getText().toString());
            String extra1 = etExtra1.getText().toString();
            String extra2 = etExtra2.getText().toString();

            int tipo = spTipo.getSelectedItemPosition();

            try {
                if (tipo == 0) {
                    Banco.listaMidias.add(new Musica(titulo, ano, extra1, extra2));
                } else if (tipo == 1) {
                    Banco.listaMidias.add(new Video(titulo, ano, extra1, Integer.parseInt(extra2)));
                } else {
                    Banco.listaMidias.add(new Podcast(titulo, ano, extra1, Integer.parseInt(extra2)));
                }

                Toast.makeText(this, "Mídia cadastrada!", Toast.LENGTH_SHORT).show();
                finish();

            } catch (Exception e) {
                Toast.makeText(this, "Preencha corretamente os campos!", Toast.LENGTH_SHORT).show();
            }
        });
        Button btnVoltar = findViewById(R.id.btnVoltar);

        btnVoltar.setOnClickListener(v -> {
            finish();
        });
    }
}