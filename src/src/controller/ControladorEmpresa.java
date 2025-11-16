package controller;

import model.DonoEmpresa;
import model.Empresa;
import model.Restaurante;
import model.Usuario;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ControladorEmpresa {

    private Map<Integer, Empresa> enterprisesById;
    private int nextEnterpriseId;
    private ControladorUsuario userController; // Referência para validar o dono

    public ControladorEmpresa(ControladorUsuario userController) {
        this.userController = userController;
        this.zerarSistema();
    }

    public void zerarSistema() {
        this.enterprisesById = new HashMap<>();
        this.nextEnterpriseId = 1;
    }

    public int criarEmpresa(String tipoEmpresa, int idDono, String nome, String endereco, String tipoCozinha) {

        Usuario dono = this.userController.getUsuarioPorId(idDono);
        if (!(dono instanceof DonoEmpresa)) {
            throw new IllegalArgumentException("Usuario nao pode criar uma empresa");
        }

        if (ValidacaoHelper.ehNuloOuVazio(tipoEmpresa) || !tipoEmpresa.equals("restaurante")) {
            throw new IllegalArgumentException("Tipo de empresa invalido");
        }

        if (ValidacaoHelper.ehNuloOuVazio(nome) || ValidacaoHelper.ehNuloOuVazio(endereco) || ValidacaoHelper.ehNuloOuVazio(tipoCozinha)) {
            throw new IllegalArgumentException("Campos invalidos");
        }

        for (Empresa e : enterprisesById.values()) {
            if (e.getNome().equals(nome)) {
                if (e.getIdDono() != idDono) {
                    throw new IllegalArgumentException("Empresa com esse nome ja existe");
                }
                if (e.getEndereco().equals(endereco)) {
                    throw new IllegalArgumentException("Proibido cadastrar duas empresas com o mesmo nome e local");
                }
            }
        }

        Empresa novaEmpresa = new Restaurante(nextEnterpriseId, idDono, nome, endereco, tipoCozinha);
        this.enterprisesById.put(nextEnterpriseId, novaEmpresa);

        return this.nextEnterpriseId++;
    }

    public String getEmpresasDoUsuario(int idDono) {
        Usuario dono = this.userController.getUsuarioPorId(idDono);
        if (!(dono instanceof DonoEmpresa)) {
            throw new IllegalArgumentException("Usuario nao pode criar uma empresa");
        }

        List<List<String>> empresasList = this.enterprisesById.values().stream()
                .filter(e -> e.getIdDono() == idDono)
                .map(e -> List.of(e.getNome(), e.getEndereco()))
                .collect(Collectors.toList());

        return "{" + empresasList.toString() + "}";
    }

    public String getAtributoEmpresa(int idEmpresa, String atributo) {
        Empresa empresa = this.enterprisesById.get(idEmpresa);

        if (empresa == null) {
            throw new IllegalArgumentException("Empresa nao cadastrada");
        }
        if (ValidacaoHelper.ehNuloOuVazio(atributo)) {
            throw new IllegalArgumentException("Atributo invalido");
        }

        switch (atributo) {
            case "nome":
                return empresa.getNome();
            case "endereco":
                return empresa.getEndereco();
            case "tipoCozinha":
                if (empresa instanceof Restaurante) {
                    return ((Restaurante) empresa).getTipoCozinha();
                }
                break;
            case "dono":
                Usuario dono = this.userController.getUsuarioPorId(empresa.getIdDono());
                return dono.getNome();
        }

        throw new IllegalArgumentException("Atributo invalido");
    }

    public int getIdEmpresa(int idDono, String nome, int indice) {
        if (ValidacaoHelper.ehNuloOuVazio(nome)) {
            throw new IllegalArgumentException("Nome invalido");
        }
        if (indice < 0) {
            throw new IllegalArgumentException("Indice invalido");
        }

        List<Empresa> empresasEncontradas = this.enterprisesById.values().stream()
                .filter(e -> e.getIdDono() == idDono && e.getNome().equals(nome))
                .collect(Collectors.toList());

        if (empresasEncontradas.isEmpty()) {
            throw new IllegalArgumentException("Nao existe empresa com esse nome");
        }
        if (indice >= empresasEncontradas.size()) {
            throw new IllegalArgumentException("Indice maior que o esperado");
        }

        return empresasEncontradas.get(indice).getId();
    }

    public Empresa getEmpresaPorId(int id) {
        Empresa empresa = this.enterprisesById.get(id);
        if (empresa == null) {
            throw new IllegalArgumentException("Empresa nao encontrada");
        }
        return empresa;
    }
}