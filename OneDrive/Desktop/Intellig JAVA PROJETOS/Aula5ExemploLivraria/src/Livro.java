//Classe Livro
public class Livro {
    private String titulo;
    private String autor;
    private String anoPublicacao;
    private double preco;

    //Construtor
    public Livro(String titulo, String autor, String anoPublicacao, double p) {
        this.titulo = titulo;
        this.autor = autor;
        this.anoPublicacao = anoPublicacao;
        this.preco = p;
    }


        /*Metódos Getters  //retorna o valor de um atributo private .Sempre public , sem parâmetros, tipode retorno=
        tipo de atributo.Nunca modifica nada.
        */

        public String getTitulo()          {return titulo; }
        public String getAutor()           {return autor; }
        public String getanoPublicacao()   {return anoPublicacao; }
        public double getPreco()           {return preco; }

    }



