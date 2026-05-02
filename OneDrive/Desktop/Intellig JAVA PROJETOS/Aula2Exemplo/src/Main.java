public class Main {  //função principal, onde chama os metodos.
    public static void main(String[] args){
        Smartphone s1 = new Smartphone();    // instanciando um produto a classe Smartphone
        s1.modelo = "iphone 17 pro max";   // Operador ponto . acessando os membros do objeto

        Smartphone s2 = new Smartphone();
        s2.modelo = "Motorola Edge";

    s1.fazerLigacao( "marido");

    System.out.println("Bateria do s1: " +s1.bateria + "%");
    System.out.println("Bateria do s2: " +s1.bateria + "%");

        s2.fazerLigacao( "mulher");

        System.out.println("Bateria do s1: " +s1.bateria + "%");
        System.out.println("Bateria do s2: " +s1.bateria + "%");



    }
}