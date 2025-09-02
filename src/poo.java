import java.security.PublicKey;
import java.util.ArrayList;


public class poo {

    public static void main (String[] args){ /* <= Metodo para executar as tarefas*/
        Carro meucarro = new Carro("Fusion");
        Carro meucarro2 = new Carro("Saveiro");
        Carro meucarro3 = new Carro("Azera");


        meucarro3.acelerar();
        meucarro2.acelerar();
        meucarro.acelerar();
//        System.out.println();
    }



}

class Carro {
    String modelo;

    public Carro(String modelo){  // <= Metodo Construtor;
        this.modelo = modelo;
    }

    public void acelerar(){
        System.out.println("Acelerando o carro " + this.modelo);
    }

}
