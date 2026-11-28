package view;

import app.Sistema;
import model.Aluno;
import model.Area;
import model.CadastroDuplicadoException;
import model.Concluinte;
import model.Curso;
import model.Ingressante;
import model.ItemNaoEncontradoException;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Locale;
import java.util.Scanner;

/**
 * Classe com as rotinas de entrada e saída do projeto
 * @author Hilario Seibel Junior, Gariela Prajo Beretta e Izabelly Cristine Glassiner Coutinho
 */
public class Entrada {

    /**
     * Se houver um arquivo input.txt na pasta em que o projeto está sendo executado,
     * define que o Scanner vai ler deste arquivo e não do teclado.
     * Se o arquivo não existir, define que o Scanner vai ler da entrada padrão (teclado)
     * NÃO ALTERE O ESTE CODIGO!!!!
     * @return Um objeto da classe Scanner de onde a entrada será lida
     */
    public static Scanner abrirEntrada() {
        Scanner input = null;
        try {
            // Se houver um arquivo input.txt, o Scanner vai ler dele.
            input = new Scanner(new FileInputStream("input.txt")).useLocale(Locale.US);
        } catch (FileNotFoundException e) {
            // Caso contrário, vai ler do teclado.
            // Locale.US para que o Java sempre leia double com "pontos" ao invés de "vírgulas"
            input = new Scanner(System.in).useLocale(Locale.US);
        }
        finally {
            return input;
        }
    }

    /**
     * Fecha o Scanner antes de sair do programa.
     * @param input: Um objeto da classe Scanner de onde a entrada está sendo lida
     */
    public static void fecharEntrada(Scanner input) {
        input.close();
    }

    /**
     * Faz a leitura de uma linha inteira
     * @param msg: Mensagem que será exibida ao usuário
     * @param input: Um objeto da classe Scanner de onde a entrada está sendo lida
     * @return Uma String contendo a linha que foi lida
     */
    public static String lerLinha(String msg, Scanner input) {
        // Imprime uma mensagem ao usuário, lê uma e retorna esta linha
        System.out.print(msg);
        String linha = input.nextLine();
        return linha.trim();
    }

    /**
     * Faz a leitura de um número inteiro
     * @param msg: Mensagem que será exibida ao usuário
     * @param input: Um objeto da classe Scanner de onde a entrada está sendo lida
     * @return O número digitado pelo usuário convertido para int
     */
    public static int lerInteiro(String msg, Scanner input) throws NumberFormatException {
        // Imprime uma mensagem ao usuário, lê uma linha contendo um inteiro e retorna este inteiro
        String linha = Entrada.lerLinha(msg, input);
        return Integer.parseInt(linha);
    }

    /**
     * Imprime o menu principal, lê a opção escolhida pelo usuário e retorna a opção selecionada.
     * @return Inteiro contendo a opção escolhida pelo usuário
     */
    public static int menu(Scanner input) {
        // Imprime o menu principal, lê a opção escolhida pelo usuário e retorna a opção selecionada.
        String msg = "*********************\n" +
                "Escolha uma opção:\n" +
                "1) Cadastro\n" +
                "2) Relatórios\n" +
                "0) Sair\n";

        int op = -1;
        boolean continua = true;

        while (continua) {
            try {
                op = Entrada.lerInteiro(msg, input);

                if (op < 0 || op > 2) {
                    System.out.println("Opção inválida. Tente novamente: ");
                } else {
                    continua = false;
                }
            } catch (NumberFormatException e) {
                System.out.println("Opção inválida. Tente novamente: ");
            }
        }

        return op;
    }

    public static void menu_cadastro(Sistema s, Scanner input) {
        String msg = "*********************\n" +
                "1) Cadastrar Área\n" +
                "2) Cadastrar Curso\n" +
                "3) Cadastrar Aluno Ingressante\n" +
                "4) Cadastrar Aluno Concluinte\n" +
                "5) Cadastrar Resposta de Questionário\n" +
                "6) Cadastrar Resultado de Prova\n" +
                "0) Voltar\n";

        boolean repetir = true;

        while (repetir) {
            try {
                int op = Entrada.lerInteiro(msg, input);

                if (op == 0) return;

                repetir = false;

                switch(op) {
                    case 1:
                        Entrada.cadArea(s, input);
                        break;
                    case 2:
                        Entrada.cadCurso(s, input);
                        break;
                    case 3:
                        Entrada.cadIngressante(s, input);
                        break;
                    case 4:
                        Entrada.cadConcluinte(s, input);
                        break;
                    case 5:
                        Entrada.cadResposta(s, input);
                        break;
                    case 6:
                        Entrada.cadProva(s, input);
                        break;
                    default:
                        System.out.println("Opção Inválida.");
                        repetir = true;
                }
            }
            // NumberFormatException vem antes porque é subclasse de IllegalArgumentException
            catch (NumberFormatException e) {
                System.out.println("Erro: valor inválido, era esperado um número.");
                repetir = true;
            } catch (IllegalArgumentException e) {
                System.out.println("Erro: " + e.getMessage());
                repetir = true;
            } catch (CadastroDuplicadoException e) {
                System.out.println("Erro: " + e.getMessage());
                repetir = true;
            } catch (ItemNaoEncontradoException e) {
                System.out.println("Erro: " + e.getMessage());
                repetir = true;
            }
        }
    }

    public static void cadArea(Sistema s, Scanner input) throws CadastroDuplicadoException {
        String nome = Entrada.lerLinha("Digite o nome da área: ", input);
        String codigo = Entrada.lerLinha("Digite o código da área: ", input);

        s.cadastrarArea(new Area(nome, codigo));
        System.out.println("Área cadastrada com sucesso!");
        Entrada.salvarDados(s);
    }

    public static void cadCurso(Sistema s, Scanner input)
            throws CadastroDuplicadoException, ItemNaoEncontradoException {
        String nome = Entrada.lerLinha("Digite o nome do curso: ", input);
        String codigo = Entrada.lerLinha("Digite o código do curso: ", input);

        System.out.println("Áreas cadastradas:");
        for (Area a : s.getAreas()) {
            System.out.println(a);
        }

        String codigoArea = Entrada.lerLinha("Digite o código da área do curso: ", input);
        Area area = Entrada.buscarArea(s, codigoArea);

        s.cadastrarCurso(new Curso(codigo, nome), area);
        System.out.println("Curso cadastrado com sucesso!");
        Entrada.salvarDados(s);
    }

    public static void cadIngressante(Sistema s, Scanner input)
            throws CadastroDuplicadoException, ItemNaoEncontradoException {
        String nome = Entrada.lerLinha("Digite o nome do ingressante: ", input);
        String matricula = Entrada.lerLinha("Digite a matrícula do ingressante: ", input);
        String textoSemestre = Entrada.lerLinha("Digite o semestre de ingresso: ", input);

        System.out.println("Cursos cadastrados:");
        for (Curso c : s.getCursos()) {
            System.out.println(c);
        }

        String codigoCurso = Entrada.lerLinha("Digite o código do curso do aluno: ", input);

        int semestre = Integer.parseInt(textoSemestre);
        Curso curso = Entrada.buscarCurso(s, codigoCurso);

        s.cadastrarAluno(new Ingressante(nome, matricula, semestre), curso);
        System.out.println("Aluno ingressante cadastrado com sucesso!");
        Entrada.salvarDados(s);
    }

    public static void cadConcluinte(Sistema s, Scanner input)
            throws CadastroDuplicadoException, ItemNaoEncontradoException {
        String nome = Entrada.lerLinha("Digite o nome do concluinte: ", input);
        String matricula = Entrada.lerLinha("Digite a matrícula do concluinte: ", input);

        System.out.println("Cursos cadastrados:");
        for (Curso c : s.getCursos()) {
            System.out.println(c);
        }

        String codigoCurso = Entrada.lerLinha("Digite o código do curso do aluno: ", input);
        Curso curso = Entrada.buscarCurso(s, codigoCurso);

        s.cadastrarAluno(new Concluinte(nome, matricula), curso);
        System.out.println("Aluno concluinte cadastrado com sucesso!");
        Entrada.salvarDados(s);
    }

    public static void cadResposta(Sistema s, Scanner input) throws ItemNaoEncontradoException {
        System.out.println("Alunos cadastrados:");
        for (Aluno a : s.getAlunos()) {
            if (!a.getQuestionarioRespondido()) {
                System.out.println(a);
            }
        }

        String matricula = Entrada.lerLinha("Digite a matrícula do aluno que respondeu ao questionário: ", input);
        Aluno aluno = Entrada.buscarAluno(s, matricula);

        aluno.cadastrarResposta();
        System.out.println("Resposta cadastrada com sucesso!");
        Entrada.salvarDados(s);
    }

    public static void cadProva(Sistema s, Scanner input) throws ItemNaoEncontradoException {
        System.out.println("Concluintes cadastrados:");
        for (Aluno a : s.getAlunos()) {
            if (a instanceof Concluinte c && !c.getPresente()) {
                System.out.println(c);
            }
        }

        String matricula = Entrada.lerLinha("Digite a matrícula do aluno que realizou a prova: ", input);
        Aluno aluno = s.getAluno(matricula);

        if (aluno instanceof Concluinte c) {
            if (c.getPresente()) {
                throw new IllegalArgumentException("o aluno " + matricula + " já tem resultado de prova cadastrado.");
            }

            String nota1 = Entrada.lerLinha("Digite o valor da nota de formação geral: ", input);
            String nota2 = Entrada.lerLinha("Digite o valor da nota de conhecimentos específicos: ", input);

            double n1 = Double.parseDouble(nota1);
            double n2 = Double.parseDouble(nota2);

            c.cadastrarProva(n1, n2);
            System.out.println("Prova cadastrada com sucesso!");
            Entrada.salvarDados(s);
        } else {
            throw new ItemNaoEncontradoException("concluinte não encontrado.");
        }
    }

    public static void menu_relatorios(Sistema s, Scanner input) {
        String msg = "*********************\n" +
                "1) Listar Resultados por Conceito\n" +
                "2) Listar Resultados por Área\n" +
                "3) Listar Alunos Irregulares\n" +
                "0) Voltar\n";

        boolean repetir = true;

        while (repetir) {
            try {
                int op = Entrada.lerInteiro(msg, input);
                repetir = false;

                if (op == 1) {
                    Entrada.relConceito(s, input);
                } else if (op == 2) {
                    Entrada.relArea(s, input);
                } else if (op == 3) {
                    Entrada.relIrregulares(s);
                } else if (op != 0) {
                    System.out.println("Opção Inválida.");
                    repetir = true;
                }
            } catch (NumberFormatException e) {
                System.out.println("Erro: valor inválido, era esperado um número.");
                repetir = true;
            } catch (IllegalArgumentException e) {
                System.out.println("Erro: " + e.getMessage());
                repetir = true;
            }
        }
    }

    public static void relConceito(Sistema s, Scanner input) {
        int conceito = Entrada.lerInteiro("Digite o conceito desejado (1 a 5): ", input);
        s.listarResultados(conceito);
    }

    public static void relArea(Sistema s, Scanner input) {
        System.out.println("Áreas cadastradas:");
        for (Area a : s.getAreas()) {
            System.out.println(a);
        }

        String nomeArea = Entrada.lerLinha("Digite o nome da área: ", input);
        s.listarResultados(nomeArea);
    }

    public static void relIrregulares(Sistema s) {
        s.listarAlunosIrregulares();
    }

    // Metodos de impressao chamados pelo Sistema

    public static void imprimirTituloConceito(int conceito) {
        System.out.println("Cursos com conceito " + conceito + ":");
    }

    public static void imprimirCursoComConceito(Curso c, Area a) {
        System.out.println(c + " - Área: " + a);
    }

    public static void imprimirNenhumCursoConceito(int conceito) {
        System.out.println("Nenhum curso com conceito " + conceito + " foi encontrado.");
    }

    public static void imprimirTituloArea(Area a) {
        System.out.println("Conceitos dos cursos da área " + a + ":");
    }

    public static void imprimirConceitoDoCurso(Curso c) {
        // Locale.US para a média sair com ponto (8.73) e não com vírgula
        String media = String.format(Locale.US, "%.2f", c.calcularMedia());
        System.out.println(c + " - Média: " + media + " - Conceito: " + c.calcularConceito());
    }

    public static void imprimirNenhumCursoNaArea(String nomeArea) {
        System.out.println("Nenhum curso na área " + nomeArea + " foi encontrado.");
    }

    public static void imprimirTituloIrregulares() {
        System.out.println("Alunos irregulares com o ENADE:");
    }

    public static void imprimirAlunoIrregular(Aluno a, Curso c) {
        System.out.println(a + " - Curso: " + c);
    }

    public static void imprimirFimDaEntrada() {
        System.out.println();
        System.out.println("Fim da entrada de dados. Encerrando o programa.");
    }

    // Metodos de persistencia

    public static void carregarDados(Sistema s) {
        try {
            s.carregarDados();
        } catch (IOException e) {
            System.out.println("Erro ao carregar os dados salvos: " + e.getMessage());
            System.out.println("O sistema será iniciado sem dados cadastrados.");
        }
    }

    private static void salvarDados(Sistema s) {
        try {
            s.salvarDados();
        } catch (IOException e) {
            System.out.println("Erro ao salvar os dados no arquivo: " + e.getMessage());
        }
    }

    // Metodos de busca usados pelos cadastros

    private static Area buscarArea(Sistema s, String codigo) throws ItemNaoEncontradoException {
        Area encontrada = s.getArea(codigo);

        if (encontrada == null) {
            throw new ItemNaoEncontradoException("área não encontrada.");
        }
        return encontrada;
    }

    private static Curso buscarCurso(Sistema s, String codigo) throws ItemNaoEncontradoException {
        Curso encontrado = s.getCurso(codigo);

        if (encontrado == null) {
            throw new ItemNaoEncontradoException("curso não encontrado.");
        }
        return encontrado;
    }

    private static Aluno buscarAluno(Sistema s, String matricula) throws ItemNaoEncontradoException {
        Aluno encontrado = s.getAluno(matricula);

        if (encontrado == null) {
            throw new ItemNaoEncontradoException("aluno não encontrado.");
        }
        return encontrado;
    }

}
