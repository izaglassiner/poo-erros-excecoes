package model;

public class Validador {

    public static void validarTexto(String texto, String campo) throws IllegalArgumentException {
        if (texto == null || texto.trim().isEmpty()) {
            throw new IllegalArgumentException("o campo " + campo + " não pode ficar vazio.");
        }

        if (texto.contains(";")) {
            throw new IllegalArgumentException("o campo " + campo + " não pode conter o caractere ';'.");
        }
    }
}
