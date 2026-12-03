//Representa um dado de seis faces.
package pt.ips.model;

import java.util.Random;

//Representa um dado de seis faces.
  
public class Dado {

    private Random random;

    public Dado() {
        this.random = new Random();
    }

//Lança o dado. E devolve um valor aleatório entre 1 e 6.
     
    public int lancar() {
        return random.nextInt(6) + 1;
    }
}