package com.example.atividade3.Model;

public class Video extends Midia {
    private final String diretor;
    private final int duracao;

    public Video(String titulo, int ano, String diretor, int duracao) {
        super(titulo, ano);
        this.diretor = diretor;
        this.duracao = duracao;
    }

    @Override
    public String reproduzir() {
        return "Reproduzindo vídeo: " + titulo + " dirigido por " + diretor;
    }

    @Override
    public String exibirDetalhes() {
        return "[Vídeo] Título: " + titulo +
                " | Ano: " + ano +
                " | Diretor: " + diretor +
                " | Duração: " + duracao + " min";
    }
}