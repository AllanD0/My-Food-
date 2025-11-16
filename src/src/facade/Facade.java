package facade;

import controller.ControladorEmpresa;
import controller.ControladorPedido;
import controller.ControladorProduto;
import controller.ControladorUsuario;
import java.util.List;

public class Facade {

    private static ControladorUsuario controladorUsuario;
    private static ControladorEmpresa controladorEmpresa;
    private static ControladorProduto controladorProduto;
    private static ControladorPedido controladorPedido;

    public Facade() {
        this.iniciarSistema();
    }

    private void iniciarSistema() {
        if (controladorUsuario == null) {
            controladorUsuario = new ControladorUsuario();
        }
        if (controladorEmpresa == null) {
            controladorEmpresa = new ControladorEmpresa(controladorUsuario);
        }
        if (controladorProduto == null) {
            controladorProduto = new ControladorProduto(controladorEmpresa);
        }
        if (controladorPedido == null) {
            controladorPedido = new ControladorPedido(controladorUsuario, controladorEmpresa, controladorProduto);
        }
    }

    public void zerarSistema() {
        controladorUsuario = new ControladorUsuario();
        controladorEmpresa = new ControladorEmpresa(controladorUsuario);
        controladorProduto = new ControladorProduto(controladorEmpresa);
        controladorPedido = new ControladorPedido(controladorUsuario, controladorEmpresa, controladorProduto);
    }

    public void encerrarSistema() {
    }

    // --- US1 ---

    public void criarUsuario(String nome, String email, String senha, String endereco) {
        try {
            controladorUsuario.criarCliente(nome, email, senha, endereco);
        } catch (IllegalArgumentException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    public void criarUsuario(String nome, String email, String senha, String endereco, String cpf) {
        try {
            controladorUsuario.criarDonoEmpresa(nome, email, senha, endereco, cpf);
        } catch (IllegalArgumentException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    public int login(String email, String senha) {
        try {
            return controladorUsuario.login(email, senha);
        } catch (IllegalArgumentException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    public String getAtributoUsuario(int id, String atributo) {
        try {
            return controladorUsuario.getAtributoUsuario(id, atributo);
        } catch (IllegalArgumentException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    // --- US2 ---

    public int criarEmpresa(String tipoEmpresa, int dono, String nome, String endereco, String tipoCozinha) {
        try {
            return controladorEmpresa.criarEmpresa(tipoEmpresa, dono, nome, endereco, tipoCozinha);
        } catch (IllegalArgumentException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    public String getEmpresasDoUsuario(int idDono) {
        try {
            return controladorEmpresa.getEmpresasDoUsuario(idDono);
        } catch (IllegalArgumentException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    public String getAtributoEmpresa(int empresa, String atributo) {
        try {
            return controladorEmpresa.getAtributoEmpresa(empresa, atributo);
        } catch (IllegalArgumentException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    public int getIdEmpresa(int idDono, String nome, int indice) {
        try {
            return controladorEmpresa.getIdEmpresa(idDono, nome, indice);
        } catch (IllegalArgumentException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    // --- US3 ---

    public int criarProduto(int empresa, String nome, float valor, String categoria) {
        try {
            return controladorProduto.criarProduto(empresa, nome, valor, categoria);
        } catch (IllegalArgumentException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    public void editarProduto(int produto, String nome, float valor, String categoria) {
        try {
            controladorProduto.editarProduto(produto, nome, valor, categoria);
        } catch (IllegalArgumentException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    public String getProduto(String nome, int empresa, String atributo) {
        try {
            return controladorProduto.getProduto(nome, empresa, atributo);
        } catch (IllegalArgumentException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    public String listarProdutos(int empresa) {
        try {
            return controladorProduto.listarProdutos(empresa);
        } catch (IllegalArgumentException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    // --- US4 ---

    public int criarPedido(int cliente, int empresa) {
        try {
            return controladorPedido.criarPedido(cliente, empresa);
        } catch (IllegalArgumentException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    public void adicionarProduto(int numero, int produto) {
        try {
            controladorPedido.adicionarProduto(numero, produto);
        } catch (IllegalArgumentException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    public String getPedidos(int numero, String atributo) {
        try {
            return controladorPedido.getPedidos(numero, atributo);
        } catch (IllegalArgumentException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    public void fecharPedido(int numero) {
        try {
            controladorPedido.fecharPedido(numero);
        } catch (IllegalArgumentException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    public void removerProduto(int pedido, String produto) {
        try {
            controladorPedido.removerProduto(pedido, produto);
        } catch (IllegalArgumentException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    public int getNumeroPedido(int cliente, int empresa, int indice) {
        try {
            return controladorPedido.getNumeroPedido(cliente, empresa, indice);
        } catch (IllegalArgumentException e) {
            throw new RuntimeException(e.getMessage());
        }
    }
}