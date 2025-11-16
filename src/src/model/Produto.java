package model;

import java.util.Locale;

public class Produto {

    private int id;
    private int idEmpresa;
    private String nome;
    private float valor;
    private String categoria;

    public Produto(int id, int idEmpresa, String nome, float valor, String categoria) {
        this.id = id;
        this.idEmpresa = idEmpresa;
        this.nome = nome;
        this.valor = valor;
        this.categoria = categoria;
    }

    public int getId() {
        return id;
    }

    public int getIdEmpresa() {
        return idEmpresa;
    }

    public String getNome() {
        return nome;
    }

    public String getCategoria() {
        return categoria;
    }

    public float getValor() {
        return valor;
    }

    public String getValorFormatado() {
        return String.format(Locale.US, "%.2f", this.valor);
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setValor(float valor) {
        this.valor = valor;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }
}