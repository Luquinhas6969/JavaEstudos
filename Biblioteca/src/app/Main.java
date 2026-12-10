package app;

import entities.Autor;
import entities.Livro;

public class Main {

	public static void main(String[] args) {

		Autor autor1 = new Autor("Machado de Assis", "Brasileira");
		Autor autor2 = new Autor("J. K. Rowling", "Britânica");

		Livro livro1 = new Livro("Dom Casmurro", 1899, autor1);
		Livro livro2 = new Livro("Memórias Póstumas de Brás Cubas", 1881, autor1);
		Livro livro3 = new Livro("O Cartomante" , 1884, autor1);
		Livro livro4 = new Livro("O Alienista", 1882, autor1);
		
		
		Livro livro5 = new Livro("Harry Potter e a Pedra Filosofal", 1997, autor2);
		Livro livro6 = new Livro("Harry Potter e a Câmara Secreta", 1998, autor2);
		Livro livro7 = new Livro("Harry Potter e o Prisioneiro de Azkaban", 1999, autor2);
		Livro livro8 = new Livro("Harry Potter e a Ordem da Fênix", 2003, autor2);
		
		livro1.exibirDetalhes();
        livro2.exibirDetalhes();
        livro3.exibirDetalhes();
        livro4.exibirDetalhes();
        livro5.exibirDetalhes();
        livro6.exibirDetalhes();
        livro7.exibirDetalhes();
        livro8.exibirDetalhes();
		
		
		

	}
}
