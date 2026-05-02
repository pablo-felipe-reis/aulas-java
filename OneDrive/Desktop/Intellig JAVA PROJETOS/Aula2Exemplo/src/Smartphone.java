public class Smartphone {  //Classe , o arquivo precisa ser salvo com o mesmo nome.
    String modelo;   //atributos
    int bateria = 100;

    void fazerLigacao (String contato) {  //metodo ou função

        if (bateria > 0) {    //estrutura de descisão
            System.out.println("Ligando para " + contato + "...");
            bateria -= 5;

        } else{
            System.out.println("Sem Bateria para Ligar");
    }


    }


}
