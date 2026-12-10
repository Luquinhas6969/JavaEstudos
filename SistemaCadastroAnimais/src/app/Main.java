package app;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

import model.Animal;
import model.Cachorro;
import model.Gato;
import model.PorteAnimal;

public class Main {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Map<Integer, Animal> animais = new HashMap<>();

		int opcao;
		do {
			System.out.println("1- Inserir Animal: ");
			System.out.println("2- Excluir Animal: ");
			System.out.println("3- Listar todos os animais:");
			System.out.println("4- Listar cachorros: ");
			System.out.println("5- Listar gatos: ");
			System.out.println("6- Listar Animais por porte:");
			System.out.println("7 - Exibir valor total das consultas: ");
			System.out.println("8- Sair");
			System.out.println("Escolha uma opção: ");
			opcao = sc.nextInt();

			switch (opcao) {
			case 1:
				System.out.println("Código do animal: ");
				int code = sc.nextInt();

				if (animais.containsKey(code)) {
					System.out.println("Já existe um animal com esse código.");
					break;
				}
				sc.nextLine();
				System.out.println("Nome: ");
				String nome = sc.next();

				System.out.println("Idade: ");
				int idade = sc.nextInt();

				System.out.println("Peso: ");
				Double peso = sc.nextDouble();

				System.out.println("Porte [PEQUENO, MÉDIO, GRANDE]:");
				PorteAnimal porte = PorteAnimal.valueOf(sc.next().toUpperCase());

				System.out.println("Tipo - (1)Cachorro, (2)Gato: ");
				int tipo = sc.nextInt();

				if (tipo == 1) {
					System.out.println("Raça do cachorro: ");
					String raca = sc.next();
					Cachorro c = new Cachorro(code, nome, idade, peso, porte, raca);
					animais.put(code, c);
				} else if (tipo == 2) {
					System.out.println("Castrado: [true or false]:");
					boolean castrado = sc.nextBoolean();
					Gato g = new Gato(code, nome, idade, peso, porte, castrado);
					animais.put(code, g);
				}
				System.out.println("Animal Cadastrado!");
				break;

			case 2:
				System.out.println("Insira o código do animal:");
				int chave = sc.nextInt();
				Animal removido = animais.remove(chave);

				if (removido != null) {
					System.out.println("Animal removido!");
				} else {
					System.out.println("Código não encontrado!");
				}
				break;

			case 3:
				List<Animal> lista = new ArrayList<>(animais.values());
				Collections.sort(lista);

				for (Animal a : lista) {
					System.out.println(a);
				}
			case 4:
				List<Cachorro> cachorro = new ArrayList<>();

				for (Animal a : animais.values()) {
					if (a instanceof Cachorro) {
						cachorro.add((Cachorro) a);
					}
					Collections.sort(cachorro, Comparator.comparingDouble(Cachorro::getPeso));
				}
				for (Animal c : cachorro) {
					System.out.println(c);
				}
				break;
			case 5:
				List<Gato> gato = new ArrayList<>();

				for (Animal a : animais.values()) {
					if (a instanceof Gato) {
						gato.add((Gato) a);
					}
				}
				Collections.sort(gato, Comparator.comparingInt(Gato::getIdade));
				for (Animal g : gato) {
					System.out.println(g);
				}
				break;
			case 6:
				System.out.println("Insira o porte[PEQUENO, MÉDIO, GRANDE]:");
				PorteAnimal pt = PorteAnimal.valueOf(sc.next().toUpperCase());

				for (Animal a : animais.values()) {
					if (a.getPorte() == pt) {
						System.out.println(a);
					}
				}
				break;
			case 7:
				double valorTotal = 0;
				for (Animal a : animais.values()) {
					valorTotal += a.calcularConsulta();
				}
				System.out.println("Valor total das consultas: " + valorTotal);
				break;

			case 8:
				System.out.println("Encerrando Programa...");
				break;

			default:
				System.out.println("Opção Inválida.");
			}
		} while (opcao != 8);
		sc.close();
	}
}
