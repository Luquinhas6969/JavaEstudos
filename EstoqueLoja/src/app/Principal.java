package app;

import java.util.Scanner;

import entities.Produtos;

public class Principal {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		Produtos[] p = new Produtos[3];

		boolean flag = true;

		while (flag) {
			System.out.println("Digite 0 para encerrar!");

			System.out.println("1 - Adicionar Produtos.");
			System.out.println("2 - Remover estoque.");
			System.out.println("3 - Calcular Valor estoque.");
			System.out.println("Selecione uma opção: ");
			int opcao = sc.nextInt();

			if (opcao == 1) {

				for (int i = 0; i < p.length; i++) {

					System.out.println("Nome: ");
					String nome = sc.next();
					

					System.out.println("Código: ");
					int codigo = sc.nextInt();
					
					System.out.println("Preço:");
					double preco = sc.nextDouble();
					

					System.out.println("Quantidade estoque:");
					int estoquequant = sc.nextInt();
					
					p[i] = new Produtos(codigo, nome, preco, estoquequant);

					
				}
			} else if (opcao == 2) {
				System.out.println("Insira o nome do produto: ");
				String prod = sc.next();
				for (int i = 0; i < p.length; i++) {
					if (p[i] != null && p[i].getNome().equalsIgnoreCase(prod)) {
						System.out.println("Quantidade que deseja remover de" + p[i].getNome() + " :");
						int quantEst = sc.nextInt();
						p[i].removerEstoque(quantEst);
						System.out.println("Estoque Removido!");
					}
				}
			} else if (opcao == 3) {
				System.out.println("Deseja calcular o o valor de estoque de qual produto: ");
				String prod = sc.next();
				for (int i = 0; i < p.length; i++) {
					if (p[i] != null && p[i].getNome().equalsIgnoreCase(prod)) {
						double valor = p[i].calcularValorEstoque();
						System.out.println("Valor do estoque de " + p[i].getNome() + " :" + valor);

					}
				}
			} else if (opcao == 0) {
				flag = false;
				System.out.println("Fechando...");
			}

		}

	}
}
