package com.example.atividade3.Model;

public class Podcast extends Midia {
    private final String anfitriao;
    private final int episodio;

    public Podcast(String titulo, int ano, String anfitriao, int episodio) {
        super(titulo, ano);
        this.anfitriao = anfitriao;
        this.episodio = episodio;
    }

    @Override
    public String reproduzir() {
        return "Tocando podcast: Episódio " + episodio +
                " de " + titulo + " com " + anfitriao;
    }

    @Override
    public String exibirDetalhes() {
        return "[Podcast] Título: " + titulo +
                " | Ano: " + ano +
                " | Anfitrião: " + anfitriao +
                " | Episódio: " + episodio;
    }
}