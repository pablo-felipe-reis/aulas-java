// Exemplo de um simulador de notas alunos

import java.util.Scanner; // Necessário para a leitura de dados.

public class SimuladorNotas {

    public static void simular() {
        //1. Criar o leitor para entrada de dados.
        Scanner leitor = new Scanner(System.in);

        //2. Pedir o Nome do Aluno
        System.out.print("Digite o nome do Aluno: ");
        String nome = leitor.nextLine();

        //3. Perguntar a quantidade de notas
        System.out.print("Quantas notas serao lancadas para o " + nome + "? ");
        int quantidade = leitor.nextInt();

        //4. Criar o "Array" para guardar as notas (Tamanho definido pelo usuário)
        double[] notas = new double[quantidade];
        double soma = 0;

        //5. "Loop" para ler as notas e armazenar no Array
        for (int i = 0; i < quantidade; i++) {
            System.out.print("Digite a nota " + (i + 1) + " : ");
            notas[i] = leitor.nextDouble();
            soma += notas[i]; // Acumular a soma das notas
        }

        //6. Calcular a média (FORA do loop)
        double media = soma / quantidade;

        //7. Exibir o resultado final com a média formatada
        System.out.println("\n--- Resultado final ---");
        System.out.printf("Media de %s : %.2f\n", nome, media);

        //8. Lógica de decisão
        if (media >= 6.0) {
            System.out.println("Parabens " + nome + "! Voce Passou!");
        } else {
            System.out.println("Estude mais, " + nome + "!");
        }

        // Fechar o leitor (Boas práticas)
        leitor.close();
    }

}