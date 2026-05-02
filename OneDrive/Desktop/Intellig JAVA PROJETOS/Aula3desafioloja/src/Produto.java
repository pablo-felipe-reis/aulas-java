/* public class Produto {  // Uma AULA3
    String nome;
    double preco;
    int quantidade;

    void exibirDados() {
        System.out.println("Produto: " + nome);
        System.out.println("Preço: R$ " + preco);
    }
    void adicionarEstoque(int qtd) {
        quantidade += qtd;
    }

    void removerEstoque(int qtd) {
        if (qtd <= quantidade && qtd > 0) {
            quantidade -= qtd;
        } else {
            System.out.println("Estoque insuficiente ou quantidade inválida!");
        }
    }


} */
    class Produto{  // Quando não coloca nada , automaticamente a classe é public

    /*
    Atributos private (Encapsulamento)

    nenhum código externo acessa p.nome diretamente -o compilador recusa.
    O dados só trafega pelos metódos da própria classe.

     */


    private String nome;
    private double preco;
    private int quantidade;


    /*

        Construtor Inicializa o Objeto

        com new Produto("mouse" ,99,90,10) o objeto já nasce com todos os dados preenchidos .
        Não é possível criar um Produto sem nome, preço e quantidade.
        TEM SEMPRE O MESMO NOME DA CLASSE.
     */
    public Produto(String nome,double preco,int qtd){

        this.nome = nome;     //This, usado para diferenciar os atributos de mesmo nome da classe.
        this.preco =preco;
        this.quantidade = qtd;

    }


    /*Getters públicos (leitura)
     Permitem ler os valores de fora , mas nunca alterá-los diretamente - a escrita continua protegida*/


    public String getNome() {
        return this.nome;
    }

    public double getPreco() {
        return this.preco;
    }

    public int getQuantidade() {
        return this.quantidade;
    }

    //Setter privado com validação

    private void setPreco(double p){
        if (p < 0){
            System.out.println("Invalido!");
            this.preco = 0;

        }else {
            this.preco = p;
        }
    }

    // Método para aplicar desconto
    public void aplicarDesconto(double percentual) {

        if (percentual > 0 && percentual <= 100) {
            preco = preco - (preco * percentual / 100);
        } else {
            System.out.println("Percentual inválido!");
        }
    }

    // Exibir dados
    public void exibirDados() {
        System.out.println(nome + " - R$ " + preco + " - Estoque: " + quantidade);
    }





    }








