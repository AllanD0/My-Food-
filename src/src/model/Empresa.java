package model;

public abstract class Empresa {

    private int id;
    private int idDono;
    private String nome;
    private String endereco;

    public Empresa(int id, int idDono, String nome, String endereco) {
        this.id = id;
        this.idDono = idDono;
        this.nome = nome;
        this.endereco = endereco;
    }

    public int getId() {
        return id;
    }

    public int getIdDono() {
        return idDono;
    }

    public String getNome() {
        return nome;
    }

    public String getEndereco() {
        return endereco;
    }
}