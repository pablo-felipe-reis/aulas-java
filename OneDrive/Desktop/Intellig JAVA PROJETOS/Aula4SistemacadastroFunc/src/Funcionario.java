public class Funcionario {
    // ==================== ATRIBUTOS PRIVATE ====================
    private String nome;
    private String cargo;
    private double salario;
    private int matricula;

    // ==================== CONSTRUTOR ====================
    /*
    this.nome → refere-se ao ATRIBUTO da classe (o private String nome)
    = nome → recebe o VALOR passado como parâmetro
    setSalario(salario) → chama o método setter privado que aplica validação
    Por que usar this? Para diferenciar o atributo (this.nome) do parâmetro (nome).
    */
    public Funcionario(String nome, String cargo, double salario, int matricula) {
        this.nome = nome;
        this.cargo = cargo;
        this.matricula = matricula;
        setSalario(salario);  // Usa o setter privado para validar
    }

    // ==================== GETTERS PÚBLICOS ====================
    /*
    public → pode ser acessado de fora
    String → retorna um texto
    getNome() → nome do método (padrão: get + NomeAtributo)
    return nome → devolve o valor do atributo private
    */
    public String getNome() {
        return nome;
    }

    public String getCargo() {
        return cargo;
    }

    public double getSalario() {
        return salario;
    }

    public int getMatricula() {
        return matricula;
    }

    // ==================== SETTER PRIVADO ====================
    /*
    private → só pode ser chamado DENTRO da classe Funcionario
    void → não retorna nada
    setSalario → nome do método
    (double s) → recebe o novo salário como parâmetro

    if (s >= 0) → verifica se o salário é positivo ou zero
    salario = s → se for válido, atualiza o atributo
    else → se for negativo
    System.out.println(...) → exibe mensagem de erro
    salario = 0 → define salário como 0 (valor padrão seguro)

    Por que setter privado? Para garantir que apenas métodos da própria classe
    possam alterar o salário, aplicando validação sempre.
    */
    private void setSalario(double s) {
        if (s >= 0) {
            salario = s;
        } else {
            System.out.println("Erro: Salário não pode ser negativo!");
            salario = 0;
        }
    }

    // ==================== MÉTODO PRIVATE calcularBonus ====================
    /*
    private → só pode ser chamado dentro da classe
    double → retorna um número decimal (o valor do bônus)
    calcularBonus → nome do método
    (double percentual) → recebe a porcentagem de bônus

    if (percentual > 0) → valida se o percentual é positivo
    return salario * (percentual / 100) → calcula o bônus
    Ex: salário 1000, percentual 10 → 1000 * (10/100) = 1000 * 0.1 = 100
    else → se percentual for negativo ou zero
    System.out.println(...) → mostra erro
    return 0 → retorna 0 (nenhum bônus)
    */
    private double calcularBonus(double percentual) {
        if (percentual > 0) {
            return salario * (percentual / 100);
        } else {
            System.out.println("Erro: Percentual de bônus deve ser positivo!");
            return 0;
        }
    }

    // ==================== MÉTODO PUBLIC receberBonus ====================
    /*
    public → pode ser chamado de fora da classe
    void → não retorna valor
    receberBonus → nome do método

    double bonus = calcularBonus(percentual) → chama o método private calcularBonus
    e guarda o resultado na variável bonus

    if (bonus > 0) → verifica se calculou algum bônus válido
    double novoSalario = salario + bonus → soma o bônus ao salário atual
    setSalario(novoSalario) → usa o setter privado para atualizar (com validação)
    System.out.println(...) → confirmação de sucesso
    else → se bonus = 0 (percentual inválido)
    */
    public void receberBonus(double percentual) {
        double bonus = calcularBonus(percentual);  // ← LINHA IMPORTANTE QUE FALTAVA!

        if (bonus > 0) {
            double novoSalario = salario + bonus;
            setSalario(novoSalario);
            System.out.println("Bônus de R$ " + bonus + " aplicado com sucesso!");
        } else {
            System.out.println("Nenhum bônus foi aplicado.");
        }
    }
}