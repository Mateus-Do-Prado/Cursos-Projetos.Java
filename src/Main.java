/*Todo arquivo que for criar precisa declarar uma classe.
*/

import java.util.ArrayList;

//Como Declarar variáveis=> Tipo - Nome = valor, ou, var - nome = valor;
public class Main {
  //  int idade = 18;
 //   var nome = "Mateus";

    /* Numeros inteiros(Tipos):
    byte => 8 bits;
    short => 16 bits;
    int => 32 bits;
    long => 64 bits;
     */

    /* Numeros Decimais(Tipos):
   Float => 32 bits -  precisão simples;
   Double => 64 bits -  precisão Dupla;
     */

    // Classe String => representa palavras e frases-Usa aspas duplas("");

      /* Textuais(Tipos):
   char => representa um unico caracter - Usa aspas simples('');
   boolean => true ou false;
   ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
     */
    // Método:
    public static void main(String[] args){






    // Condicionais:
    boolean bool = true;

    if(bool){
        System.out.println("Verdadeiro");
    }else{
        System.out.println("Falso");
    }


    // Vetores - Arrays[]:

        int[] colecaoval = {1, 2, 3, 10, 110, 1010};

    System.out.println(colecaoval[5]);

    // Classe - ArrayList:

        ArrayList<String> nomes = new ArrayList<>();
        nomes.add("Mateus");
        nomes.add("Antonio");
        nomes.add("Luiza");
        nomes.add("Fel");
        nomes.add("Marcos");

        System.out.println(nomes.get(3));

        nomes.remove(3);

        System.out.println(nomes.get(3));




        // Loops ou Interações em JAVA:

        /* 01 => Formas de elaborar o For:
        for(declara a variavel; a condicional da variavel; manipulação da variavel){}

        ou

        for(Declara o tipo e o nome da Variavel : Variavel que contem dados){}

        Exemplo de for abaixo:
         */
        int[] nume = {10, 110, 1010};
        nume[2] = 1000;

        for(int i =0; i< nume.length; i++){ //Lendo os numeros do vetor
            System.out.println(nume[i]);
        }



        String[] nime = {"Mateus", "Marcos", "Gabriel"};
        for (String nm : nime){
            System.out.println(nm);
        }


        /* 02 => While: --------------------------------------------*/

        int crono = 1;
        while (crono <5){
            System.out.println("Estou no While!");
            crono++;
        }



        // CASTING NO JAVA:-----------------------------------------------------------------;


        //Casting forçado:
       /* double nota1 = 7.75;
        int nota2 = (int)nota1;


        //Casting implicito:
        int dia = 10;
        double diames = dia;

        //Casting Explicito:
        String idades = "19";
        int idadeint = Integer.parseInt(idades);

        String idades2 = String.valueOf(idadeint);
    */








    }


}