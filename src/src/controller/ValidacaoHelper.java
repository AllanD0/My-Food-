package controller;

public class ValidacaoHelper {
    public static boolean ehNuloOuVazio(String str) {
        return str == null || str.trim().isEmpty();
    }

    public static boolean ehEmailValido(String email) {
        if (ehNuloOuVazio(email)) return false;
        return email.contains("@") && email.length() > 3;
    }

    public static boolean ehCpfValido(String cpf) {
        if (ehNuloOuVazio(cpf)) return false;
        return cpf.length() == 14;
    }
}