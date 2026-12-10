package app;

import entities.ContaBancaria;

public class Principal {
	public static void main(String[] args) {
		
		ContaBancaria conta1 = new ContaBancaria();
		ContaBancaria conta2 = new ContaBancaria();
		
		conta1.setTitular("Janio");
		conta1.setNumero(67);
		conta1.setSaldo(-10);
		
		conta2.setTitular("Leandra");
		conta2.setNumero(10);
		conta2.setSaldo(10000);
		
		conta1.exibirDados();
		System.out.println("=========");
		conta2.exibirDados();
		
		System.out.println("=========");

		conta1.depositar(100);
		conta1.exibirDados();
		System.out.println("=========");
		
		conta2.sacar(5000);
		conta2.exibirDados();
		System.out.println("=========");

		
		conta2.transferir(conta1, 1000);
		conta1.exibirDados();
		System.out.println("=========");
		conta2.exibirDados();



		
		
	}
}
