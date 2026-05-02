public class Main {
    public static void main(String[] args) {

        // Instanciando dois funcionários usando o construtor
        Funcionario func1 = new Funcionario("Joao Silva", "Desenvolvedor", 5000.00, 1001);
        Funcionario func2 = new Funcionario("Maria Santos", "Gerente", 8000.00, 1002);

        /*

        Funcionario func1 → declara uma variável do tipo Funcionario

= new Funcionario(...) → cria um NOVO objeto na memória

"João Silva", "Desenvolvedor", 5000.00, 1001 → argumentos para o construtor

         */

        // Exibindo dados iniciais
        System.out.println("=== DADOS INICIAIS ===");
        System.out.println("Funcionario 1: " + func1.getNome() + " - " + func1.getCargo() +
                " - Salario: R$ " + func1.getSalario());
        System.out.println("Funcionario 2: " + func2.getNome() + " - " + func2.getCargo() +
                " - Salario: R$ " + func2.getSalario());


        //func1.getNome() → usa o getter público para acessar o nome (não consegue acessar func1.nome pois é private)

        // Aplicando bônus no primeiro funcionário
        System.out.println("\n=== APLICANDO BoNUS ===");
        System.out.println("Aplicando bonus de 10% para " + func1.getNome());
        func1.receberBonus(10);

        //func1.receberBonus(10) → chama método público que internamente chama o cálculo privado


        // Tentativa de acesso direto ao atributo salário (VAI GERAR ERRO)
        System.out.println("\n=== TESTANDO ENCAPSULAMENTO ===");
        System.out.println("Tentando acessar func1.salario diretamente...");
        // double valor = func1.salario;  //ERRO DE COMPILAÇÃO!
        System.out.println("ERRO: Nao e possivel acessar 'salario' diretamente porque e private!");

        /*

        func1.salario → tenta acessar diretamente o atributo private

        O compilador mostra: salario has private access in Funcionario

        Isso é a PROVA do encapsulamento funcionando!

         */

        // Acesso correto via getter
        System.out.println("\n=== ACESSO CORRETO ===");
        System.out.println("Acesso via getter: " + func1.getNome() + " tem salario de R$ " + func1.getSalario());

        // Exibindo dados finais
        System.out.println("\n=== DADOS FINAIS ===");
        System.out.println("Funcionario 1: " + func1.getNome() + " - " + func1.getCargo() +
                " - Salario: R$ " + func1.getSalario() + " - Matricula: " + func1.getMatricula());
        System.out.println("Funcionario 2: " + func2.getNome() + " - " + func2.getCargo() +
                " - Salario: R$ " + func2.getSalario() + " - Matricula: " + func2.getMatricula());


        /*

        Funcionario func1 → declara uma variável do tipo Funcionario

= new Funcionario(...) → cria um NOVO objeto na memória

"João Silva", "Desenvolvedor", 5000.00, 1001 → argumentos para o construtor


         */


/*

public → método acessível publicamente

static → pertence à classe, não precisa criar objeto para executar

void → não retorna valor

main → nome específico (ponto de entrada do programa)

String[] args → array de argumentos da linha de comando

 */


    }
}







