package app;

import modelo.Animal;
import modelo.Cachorro;
import modelo.Gato;
import modelo.Vaca;

public class Main {
	
	public static void main(String[] args) {
		
		Cachorro c1 = new Cachorro("Shake", 8);
		Cachorro c2 = new Cachorro("Jade", 3);
		Gato g1 = new Gato("Lucas", 18);
		Gato g2 = new Gato("Brenda", 19);
		Vaca v1 = new Vaca("Mimosa", 3);
		
		Animal[] vetAnimais = new Animal[5];
		
		vetAnimais[0] = c1;
		vetAnimais[1] = c2;
		vetAnimais[2] = g1;
		vetAnimais[3] = g2;
		vetAnimais[4] = v1;
		
		for(Animal a : vetAnimais) {
			a.emitirSom();
		}
		
		
		
	}
}
