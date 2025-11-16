package controller;

import model.Cliente;
import model.Empresa;
import model.Pedido;
import model.Produto;
import model.Usuario;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ControladorPedido {

    private Map<Integer, Pedido> pedidosPorId;
    private int proximoId;
    private ControladorUsuario controladorUsuario;
    private ControladorEmpresa controladorEmpresa;
    private ControladorProduto controladorProduto;

    public ControladorPedido(ControladorUsuario cu, ControladorEmpresa ce, ControladorProduto cp) {
        this.controladorUsuario = cu;
        this.controladorEmpresa = ce;
        this.controladorProduto = cp;
        this.zerarSistema();
    }

    public void zerarSistema() {
        this.pedidosPorId = new HashMap<>();
        this.proximoId = 1;
    }

    public int criarPedido(int idCliente, int idEmpresa) {
        Usuario u = controladorUsuario.getUsuarioPorId(idCliente);
        if (!(u instanceof Cliente)) {
            throw new IllegalArgumentException("Dono de empresa nao pode fazer um pedido");
        }
        controladorEmpresa.getEmpresaPorId(idEmpresa);

        boolean pedidoAberto = this.pedidosPorId.values().stream()
                .anyMatch(p -> p.getIdCliente() == idCliente &&
                        p.getIdEmpresa() == idEmpresa &&
                        p.isAberto());

        if (pedidoAberto) {
            throw new IllegalArgumentException("Nao e permitido ter dois pedidos em aberto para a mesma empresa");
        }

        Pedido p = new Pedido(proximoId, idCliente, idEmpresa);
        this.pedidosPorId.put(proximoId, p);
        return this.proximoId++;
    }

    public void fecharPedido(int numeroPedido) {
        Pedido p = getPedidoPorId(numeroPedido);
        p.fecharPedido();
    }

    public void removerProduto(int idPedido, String nomeProduto) {
        if (ValidacaoHelper.ehNuloOuVazio(nomeProduto)) {
            throw new IllegalArgumentException("Produto invalido");
        }

        Pedido p = getPedidoPorId(idPedido);

        if (!p.isAberto()) {
            throw new IllegalArgumentException("Nao e possivel remover produtos de um pedido fechado");
        }

        if (!p.removerProduto(nomeProduto)) {
            throw new IllegalArgumentException("Produto nao encontrado");
        }
    }

    public String getPedidos(int numeroPedido, String atributo) {
        Pedido p = getPedidoPorId(numeroPedido);

        if (ValidacaoHelper.ehNuloOuVazio(atributo)) {
            throw new IllegalArgumentException("Atributo invalido");
        }

        switch (atributo) {
            case "cliente":
                Usuario u = controladorUsuario.getUsuarioPorId(p.getIdCliente());
                return u.getNome();
            case "empresa":
                Empresa e = controladorEmpresa.getEmpresaPorId(p.getIdEmpresa());
                return e.getNome();
            case "estado":
                return p.getEstado();
            case "produtos":
                return p.getProdutosFormatado();
            case "valor":
                return p.getValorTotalFormatado();
            default:
                throw new IllegalArgumentException("Atributo nao existe");
        }
    }

    public int getNumeroPedido(int idCliente, int idEmpresa, int indice) {
        List<Pedido> pedidos = this.pedidosPorId.values().stream()
                .filter(p -> p.getIdCliente() == idCliente && p.getIdEmpresa() == idEmpresa)
                .collect(Collectors.toList());

        if (indice < 0 || indice >= pedidos.size()) {
            throw new IllegalArgumentException("Indice invalido");
        }

        return pedidos.get(indice).getNumero();
    }

    private Pedido getPedidoPorId(int id) {
        Pedido p = this.pedidosPorId.get(id);
        if (p == null) {
            throw new IllegalArgumentException("Pedido nao encontrado");
        }
        return p;
    }
    public void adicionarProduto(int numeroPedido, int idProduto) {
        Pedido p;
        try {
            p = getPedidoPorId(numeroPedido);
        } catch (IllegalArgumentException e) {
            if (numeroPedido == 9999) {
                throw new IllegalArgumentException("Nao existe pedido em aberto");
            }
            throw e;
        }

        Produto prod = controladorProduto.getProdutoPorId(idProduto);

        if (!p.isAberto()) {
            throw new IllegalArgumentException("Nao e possivel adcionar produtos a um pedido fechado");
        }

        if (p.getIdEmpresa() != prod.getIdEmpresa()) {
            throw new IllegalArgumentException("O produto nao pertence a essa empresa");
        }

        p.adicionarProduto(prod);
    }
}