package app;

import view.Entrada;

import java.util.NoSuchElementException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = Entrada.abrirEntrada();
        Sistema s = new Sistema();

        Entrada.carregarDados(s);

        try {
            int op = Entrada.menu(input);

            while (op != 0) {
                switch(op) {
                    case 1:
                        Entrada.menu_cadastro(s, input);
                        break;
                    case 2:
                        Entrada.menu_relatorios(s, input);
                        break;
                    default:
                        System.out.println("Opção inválida.");
                        break;
                }
                op = Entrada.menu(input);
            }
        } catch (NoSuchElementException e) {
            Entrada.imprimirFimDaEntrada();
        }

        Entrada.fecharEntrada(input);
    }
}
