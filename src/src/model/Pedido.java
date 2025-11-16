package model;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

public class Pedido {

    private int numero;
    private int idCliente;
    private int idEmpresa;
    private String estado;
    private List<Produto> produtos;
    private double valorTotal;

    public Pedido(int numero, int idCliente, int idEmpresa) {
        this.numero = numero;
        this.idCliente = idCliente;
        this.idEmpresa = idEmpresa;
        this.estado = "aberto";
        this.produtos = new ArrayList<>();
        this.valorTotal = 0.0;
    }

    public int getNumero() {
        return numero;
    }

    public int getIdCliente() {
        return idCliente;
    }

    public int getIdEmpresa() {
        return idEmpresa;
    }

    public String getEstado() {
        return estado;
    }

    public boolean isAberto() {
        return "aberto".equals(this.estado);
    }

    public void fecharPedido() {
        this.estado = "preparando";
    }

    public void adicionarProduto(Produto p) {
        this.produtos.add(p);
        this.valorTotal += p.getValor();
    }

    public boolean removerProduto(String nomeProduto) {
        for (int i = 0; i < produtos.size(); i++) {
            if (produtos.get(i).getNome().equals(nomeProduto)) {
                Produto p = produtos.remove(i);
                this.valorTotal -= p.getValor();
                return true;
            }
        }
        return false;
    }

    public String getProdutosFormatado() {
        List<String> nomes = this.produtos.stream()
                .map(Produto::getNome)
                .collect(Collectors.toList());
        return "{" + nomes.toString() + "}";
    }

    public String getValorTotalFormatado() {
        return String.format(Locale.US, "%.2f", this.valorTotal);
    }
}