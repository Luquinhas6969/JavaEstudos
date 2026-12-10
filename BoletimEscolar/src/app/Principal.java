package app;

import java.util.Scanner;

import entities.Aluno;

public class Principal {

	public static void main(String[] args) {
		Aluno[] a = new Aluno[5];

		Scanner sc = new Scanner(System.in);

		for (int i = 0; i < a.length; i++) {
			System.out.println("Insira o nome do aluno:");
			String nome = sc.next();

			System.out.println("Insira a matricula do aluno:");
			int matricula = sc.nextInt();

			System.out.println("Insira a nota 1: ");
			double nota1 = sc.nextDouble();

			System.out.println("Insira a nota 2: ");
			double nota2= sc.nextDouble();
			
			a[i] = new Aluno (matricula, nome, nota1, nota2);

		}
		for(int i = 0; i < a.length; i++) {
			a[i].exibirBoletim();
		}
		sc.close();
		
	}
}
