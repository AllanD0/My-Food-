package controller;

import model.Cliente;
import model.DonoEmpresa;
import model.Usuario;
import java.util.HashMap;
import java.util.Map;

public class ControladorUsuario {

    private Map<Integer, Usuario> usuariosPorId;
    private Map<String, Usuario> usuariosPorEmail;
    private int proximoId;

    public ControladorUsuario() {
        this.zerarSistema();
    }

    public void zerarSistema() {
        this.usuariosPorId = new HashMap<>();
        this.usuariosPorEmail = new HashMap<>();
        this.proximoId = 1;
    }

    public void criarCliente(String nome, String email, String senha, String endereco) {
        validarCamposComuns(nome, email, senha, endereco);

        Usuario cliente = new Cliente(proximoId, nome, email, senha, endereco);
        this.usuariosPorId.put(proximoId, cliente);
        this.usuariosPorEmail.put(email, cliente);
        this.proximoId++;
    }

    public void criarDonoEmpresa(String nome, String email, String senha, String endereco, String cpf) {
        if (!ValidacaoHelper.ehCpfValido(cpf)) {
            throw new IllegalArgumentException("CPF invalido");
        }

        validarCamposComuns(nome, email, senha, endereco);

        Usuario dono = new DonoEmpresa(proximoId, nome, email, senha, endereco, cpf);
        this.usuariosPorId.put(proximoId, dono);
        this.usuariosPorEmail.put(email, dono);
        this.proximoId++;
    }

    private void validarCamposComuns(String nome, String email, String senha, String endereco) {
        if (ValidacaoHelper.ehNuloOuVazio(nome)) {
            throw new IllegalArgumentException("Nome invalido");
        }
        if (!ValidacaoHelper.ehEmailValido(email)) {
            throw new IllegalArgumentException("Email invalido");
        }
        if (ValidacaoHelper.ehNuloOuVazio(senha)) {
            throw new IllegalArgumentException("Senha invalido");
        }
        if (ValidacaoHelper.ehNuloOuVazio(endereco)) {
            throw new IllegalArgumentException("Endereco invalido");
        }
        if (this.usuariosPorEmail.containsKey(email)) {
            throw new IllegalArgumentException("Conta com esse email ja existe");
        }
    }

    public int login(String email, String senha) {
        if (ValidacaoHelper.ehNuloOuVazio(email) || ValidacaoHelper.ehNuloOuVazio(senha)) {
            throw new IllegalArgumentException("Login ou senha invalidos");
        }
        Usuario usuario = this.usuariosPorEmail.get(email);
        if (usuario == null || !usuario.verificarSenha(senha)) {
            throw new IllegalArgumentException("Login ou senha invalidos");
        }
        return usuario.getId();
    }

    public String getAtributoUsuario(int id, String atributo) {
        Usuario usuario = this.usuariosPorId.get(id);
        if (usuario == null) {
            throw new IllegalArgumentException("Usuario nao cadastrado.");
        }
        if (ValidacaoHelper.ehNuloOuVazio(atributo)) {
            throw new IllegalArgumentException("Atributo invalido");
        }
        switch (atributo) {
            case "nome":
                return usuario.getNome();
            case "email":
                return usuario.getEmail();
            case "senha":
                return usuario.getSenha();
            case "endereco":
                return usuario.getEndereco();
            case "cpf":
                if (usuario instanceof DonoEmpresa) {
                    return ((DonoEmpresa) usuario).getCpf();
                } else {
                    throw new IllegalArgumentException("Atributo invalido");
                }
            default:
                throw new IllegalArgumentException("Atributo invalido");
        }
    }

    public Usuario getUsuarioPorId(int id) {
        Usuario usuario = this.usuariosPorId.get(id);
        if (usuario == null) {
            throw new IllegalArgumentException("Usuario nao cadastrado.");
        }
        return usuario;
    }
}