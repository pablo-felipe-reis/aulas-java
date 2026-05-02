import DAO.LivroDAO;
import Model.Livro;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        LivroDAO dao = new LivroDAO();
        Scanner sc = new Scanner(System.in);
        int opcao = -1;

        while (opcao != 0) {
            exibirMenu();

            try {
                System.out.print("\nDigite a opcao: ");
                opcao = sc.nextInt();
                sc.nextLine();
                executarOperacao(opcao, dao, sc);
            } catch (java.util.InputMismatchException e) {
                System.err.println("Entrada invalida. Digite um numero.");
                sc.nextLine();
                opcao = -1;
            }
        }

        sc.close();
        System.out.println("\nAte logo.");
    }

    private static void exibirMenu() {
        System.out.println("\n========================================");
        System.out.println("      SISTEMA DE BIBLIOTECA");
        System.out.println("========================================");
        System.out.println("1 - Cadastrar livro");
        System.out.println("2 - Listar todos os livros");
        System.out.println("3 - Buscar livro por ID");
        System.out.println("4 - Atualizar livro");
        System.out.println("5 - Deletar livro");
        System.out.println("6 - Buscar por autor");
        System.out.println("7 - Estatisticas da biblioteca");
        System.out.println("0 - Sair");
    }

    private static void executarOperacao(int opcao, LivroDAO dao, Scanner sc) {
        try {
            switch (opcao) {
                case 1:
                    cadastrarLivro(dao, sc);
                    break;
                case 2:
                    listarTodos(dao);
                    break;
                case 3:
                    buscarPorId(dao, sc);
                    break;
                case 4:
                    atualizarLivro(dao, sc);
                    break;
                case 5:
                    deletarLivro(dao, sc);
                    break;
                case 6:
                    buscarPorAutor(dao, sc);
                    break;
                case 7:
                    exibirEstatisticas(dao);
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opcao invalida. Tente novamente.");
            }
        } catch (SQLException e) {
            System.err.println("Erro no banco de dados: " + e.getMessage());
            e.printStackTrace();
        } catch (Exception e) {
            System.err.println("Erro inesperado: " + e.getMessage());
        }
    }

    private static void cadastrarLivro(LivroDAO dao, Scanner sc) throws SQLException {
        System.out.println("\n--- Cadastrar novo livro ---");

        System.out.print("Titulo: ");
        String titulo = sc.nextLine();

        System.out.print("Autor: ");
        String autor = sc.nextLine();

        System.out.print("Ano de publicacao: ");
        int ano = sc.nextInt();

        System.out.print("Disponivel? (1=sim, 0=nao): ");
        int resp = sc.nextInt();
        sc.nextLine();

        Livro livro = new Livro(titulo, autor, ano, resp == 1);
        dao.salvar(livro);

        System.out.println("Livro cadastrado com sucesso.");
    }

    private static void listarTodos(LivroDAO dao) throws SQLException {
        System.out.println("\n--- Todos os livros ---");

        List<Livro> livros = dao.listarTodos();

        if (livros.isEmpty()) {
            System.out.println("Nenhum livro cadastrado.");
            return;
        }

        livros.forEach(System.out::println);
        System.out.println("\nTotal: " + livros.size() + " livro(s)");
    }

    private static void buscarPorId(LivroDAO dao, Scanner sc) throws SQLException {
        System.out.println("\n--- Buscar livro por ID ---");

        System.out.print("Digite o ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        Livro livro = dao.buscarPorId(id);

        if (livro == null) {
            System.out.println("Livro com ID " + id + " nao encontrado.");
        } else {
            System.out.println("\n" + livro);
        }
    }

    private static void atualizarLivro(LivroDAO dao, Scanner sc) throws SQLException {
        System.out.println("\n--- Atualizar livro ---");

        System.out.print("Digite o ID do livro a atualizar: ");
        int id = sc.nextInt();
        sc.nextLine();

        Livro livro = dao.buscarPorId(id);

        if (livro == null) {
            System.out.println("Livro com ID " + id + " nao encontrado.");
            return;
        }

        System.out.println("\nLivro encontrado: " + livro);

        System.out.print("Novo titulo (Enter para manter '" + livro.getTitulo() + "'): ");
        String novoTitulo = sc.nextLine();
        if (!novoTitulo.isEmpty()) {
            livro.setTitulo(novoTitulo);
        }

        System.out.print("Novo autor (Enter para manter '" + livro.getAutor() + "'): ");
        String novoAutor = sc.nextLine();
        if (!novoAutor.isEmpty()) {
            livro.setAutor(novoAutor);
        }

        System.out.print("Novo ano (Enter para manter " + livro.getAnoPublicacao() + "): ");
        String anoStr = sc.nextLine();
        if (!anoStr.isEmpty()) {
            livro.setAnoPublicacao(Integer.parseInt(anoStr));
        }

        System.out.print("Disponivel? (1=sim, 0=nao, Enter para manter): ");
        String dispStr = sc.nextLine();
        if (!dispStr.isEmpty()) {
            livro.setDisponivel(Integer.parseInt(dispStr) == 1);
        }

        dao.atualizar(livro);
        System.out.println("Livro atualizado com sucesso.");
    }

    private static void deletarLivro(LivroDAO dao, Scanner sc) throws SQLException {
        System.out.println("\n--- Deletar livro ---");

        System.out.print("Digite o ID do livro a deletar: ");
        int id = sc.nextInt();
        sc.nextLine();

        Livro livro = dao.buscarPorId(id);

        if (livro == null) {
            System.out.println("Livro com ID " + id + " nao encontrado.");
            return;
        }

        System.out.println("\nLivro a deletar: " + livro);
        System.out.print("Tem certeza? (1=sim, 0=nao): ");

        int confirmacao = sc.nextInt();
        sc.nextLine();

        if (confirmacao == 1) {
            dao.excluir(id);
            System.out.println("Livro deletado com sucesso.");
        } else {
            System.out.println("Operacao cancelada.");
        }
    }

    private static void buscarPorAutor(LivroDAO dao, Scanner sc) throws SQLException {
        System.out.println("\n--- Buscar por autor ---");

        System.out.print("Digite o nome ou parte do nome do autor: ");
        String autor = sc.nextLine();

        List<Livro> livros = dao.buscarPorAutor(autor);

        if (livros.isEmpty()) {
            System.out.println("Nenhum livro encontrado para '" + autor + "'.");
        } else {
            System.out.println("\nLivros encontrados:");
            livros.forEach(System.out::println);
            System.out.println("\nTotal: " + livros.size() + " livro(s)");
        }
    }

    private static void exibirEstatisticas(LivroDAO dao) throws SQLException {
        System.out.println("\n--- Estatisticas ---");
        System.out.println(dao.gerarEstatisticas());
    }
}
