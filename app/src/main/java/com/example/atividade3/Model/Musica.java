package com.example.atividade3.Model;

public class Musica extends Midia {
    private final String artista;
    private final String album;

    public Musica(String titulo, int ano, String artista, String album) {
        super(titulo, ano);
        this.artista = artista;
        this.album = album;
    }

    @Override
    public String reproduzir() {
        return "Tocando música: " + titulo + " de " + artista;
    }

    @Override
    public String exibirDetalhes() {
        return "[Música] Título: " + titulo +
                " | Ano: " + ano +
                " | Artista: " + artista +
                " | Álbum: " + album;
    }
}