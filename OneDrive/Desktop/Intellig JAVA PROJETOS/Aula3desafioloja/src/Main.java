/* public class Main {
    public static void main(String[] args) {
        Produto mouse = new Produto();
        mouse.nome = "Mouse Gamer";
        mouse.preco = 49.90;
        mouse.quantidade = 10;

        Produto teclado = new Produto();
        teclado.nome = "Teclado Mecânico";
        teclado.preco = 199.90;
        teclado.quantidade = 5;

        mouse.adicionarEstoque(5);      // mouse estoque = 15
        teclado.removerEstoque(2);      // teclado estoque = 3

        System.out.println("=== ESTOQUE FINAL ===");
        mouse.exibirDados();
        System.out.println("Quantidade: " + mouse.quantidade);
        System.out.println("---");
        teclado.exibirDados();
        System.out.println("Quantidade: " + teclado.quantidade);
    }
} */


   /*Resumo das funções
        Função	O que faz
        exibirDados()	Mostra nome e preço sem modificar o estoque
        adicionarEstoque()	Aumenta o estoque
        removerEstoque()	Diminui o estoque com validação de quantidade
        main()	Testa as funcionalidades com exemplos reais
        Se quiser, posso mostrar como evoluir esse sistema para usar construtor, encapsulamento (private) ou listas de produtos.
        */


public class Main{
    public static void main(String[] args) {

        //Construtor garante objeto completo

        Produto mouse = new Produto("Mouse",149.90,20);
        Produto teclado = new Produto("Teclado",299.90,10);


        mouse.exibirDados();
        mouse.aplicarDesconto(10);
        mouse.exibirDados();

        // erro : atributo é private !
        //mouse.preco = - 50; <- não compila.

    }

    }