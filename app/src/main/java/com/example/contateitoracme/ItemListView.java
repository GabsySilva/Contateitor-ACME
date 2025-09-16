package com.example.contateitoracme;

public class ItemListView {

    private int foto;
    private String nome;

    public ItemListView(int foto, String nome) {
        this.nome = nome;
        this.foto = foto;
    }

    public int getFoto() {
        return foto;
    }

    public void setFoto(int foto) {
        this.foto = foto;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
}

