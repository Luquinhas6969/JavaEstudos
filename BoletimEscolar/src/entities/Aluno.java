package entities;

public class Aluno {
	private int matricula;
	private String nome;
	private double nota1;
	private double nota2;
	
	public Aluno( int matricula, String nome, double nota1, double nota2) {
		super();
		this.matricula = matricula;
		this.nome = nome;
		setNota1(nota1);
		setNota2(nota2);
		
	}
	
	
	public int getMatricula() {
		return matricula;
	}



	public void setMatricula(int matricula) {
		this.matricula = matricula;
	}



	public String getNome() {
		return nome;
	}



	public void setNome(String nome) {
		this.nome = nome;
	}



	public double getNota1() {
		return nota1;
	}



	public void setNota1(double nota1) {
		if(nota1 >=0 && nota1 <= 10) {
			this.nota1 = nota1;

		}
	}



	public double getNota2() {
		return nota2;
	}



	public void setNota2(double nota2) {
		if(nota2 >=0 && nota2 <= 10) {
		this.nota2 = nota2;
		}
	}



	public double calcularMedia( ) {
		return (nota1 + nota2) / 2;
	}
	public void verificarSituacao( ) {
		if( calcularMedia() >= 7) {
			System.out.println("Aprovado!");
		}else
			System.out.println("Reprovado!");
	}
	
	public void exibirBoletim() {
		System.out.println("Nome: " +nome);
		System.out.println("Matricula: " +matricula);
		System.out.println("Nota 1: " +nota1);
		System.out.println("Nota 2: " +nota2);
		System.out.println("Média: " +calcularMedia()); 
		verificarSituacao();
		System.out.println("==========");
		

	}
}
