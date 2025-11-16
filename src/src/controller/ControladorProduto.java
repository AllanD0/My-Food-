package controller;

import model.Empresa;
import model.Produto;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ControladorProduto {

    private Map<Integer, Produto> produtosPorId;
    private int proximoId;
    private ControladorEmpresa controladorEmpresa;

    public ControladorProduto(ControladorEmpresa controladorEmpresa) {
        this.controladorEmpresa = controladorEmpresa;
        this.zerarSistema();
    }

    public void zerarSistema() {
        this.produtosPorId = new HashMap<>();
        this.proximoId = 1;
    }

    public int criarProduto(int idEmpresa, String nome, float valor, String categoria) {
        this.controladorEmpresa.getEmpresaPorId(idEmpresa);

        validarCamposProduto(nome, valor, categoria);

        boolean existe = this.produtosPorId.values().stream()
                .anyMatch(p -> p.getIdEmpresa() == idEmpresa && p.getNome().equals(nome));

        if (existe) {
            throw new IllegalArgumentException("Ja existe um produto com esse nome para essa empresa");
        }

        Produto p = new Produto(proximoId, idEmpresa, nome, valor, categoria);
        this.produtosPorId.put(proximoId, p);
        return this.proximoId++;
    }

    public void editarProduto(int idProduto, String nome, float valor, String categoria) {
        Produto p = this.getProdutoPorId(idProduto);

        validarCamposProduto(nome, valor, categoria);

        p.setNome(nome);
        p.setValor(valor);
        p.setCategoria(categoria);
    }

    public String getProduto(String nome, int idEmpresa, String atributo) {
        Empresa empresa = this.controladorEmpresa.getEmpresaPorId(idEmpresa);

        Produto p = this.produtosPorId.values().stream()
                .filter(prod -> prod.getIdEmpresa() == idEmpresa && prod.getNome().equals(nome))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Produto nao encontrado"));

        switch (atributo) {
            case "valor":
                return p.getValorFormatado();
            case "categoria":
                return p.getCategoria();
            case "empresa":
                return empresa.getNome();
            default:
                throw new IllegalArgumentException("Atributo nao existe");
        }
    }

    public String listarProdutos(int idEmpresa) {
        this.controladorEmpresa.getEmpresaPorId(idEmpresa);

        List<String> nomes = this.produtosPorId.values().stream()
                .filter(p -> p.getIdEmpresa() == idEmpresa)
                .map(Produto::getNome)
                .collect(Collectors.toList());

        return "{" + nomes.toString() + "}";
    }

    private void validarCamposProduto(String nome, float valor, String categoria) {
        if (ValidacaoHelper.ehNuloOuVazio(nome)) {
            throw new IllegalArgumentException("Nome invalido");
        }
        if (valor < 0) {
            throw new IllegalArgumentException("Valor invalido");
        }
        if (ValidacaoHelper.ehNuloOuVazio(categoria)) {
            throw new IllegalArgumentException("Categoria invalido");
        }
    }

    public Produto getProdutoPorId(int id) {
        Produto p = this.produtosPorId.get(id);
        if (p == null) {
            throw new IllegalArgumentException("Produto nao cadastrado");
        }
        return p;
    }
}