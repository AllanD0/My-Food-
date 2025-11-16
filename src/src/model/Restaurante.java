package model;

public class Restaurante extends Empresa {

    private String tipoCozinha;

    public Restaurante(int id, int idDono, String nome, String endereco, String tipoCozinha) {
        super(id, idDono, nome, endereco);
        this.tipoCozinha = tipoCozinha;
    }

    // Getter específico
    public String getTipoCozinha() {
        return tipoCozinha;
    }
}