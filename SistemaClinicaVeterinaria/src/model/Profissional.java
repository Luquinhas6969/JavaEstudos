package model;

public class Profissional {
	
	private String nome;
	private String registro;
	private double valorHora;
	
	
	public Profissional(String nome, String registro, double valorHora) {
		super();
		this.nome = nome;
		this.registro = registro;
		this.valorHora = valorHora;
	}


	public String getNome() {
		return nome;
	}


	public void setNome(String nome) {
		this.nome = nome;
	}


	public String getRegistro() {
		return registro;
	}


	public void setRegistro(String registro) {
		this.registro = registro;
	}


	public double getValorHora() {
		return valorHora;
	}


	public void setValorHora(double valorHora) {
		this.valorHora = valorHora;
	}
	
	public int calcularValorAtendimento( int horas) {
		return (int) valorHora * horas;
	}     
	
	public void exibirDados() {
		System.out.println("Nome: " +nome);
		System.out.println("Registro: " +registro);
		System.out.println("Valor hora: " +valorHora);
		System.out.println("Valor do atendimento: " +calcularValorAtendimento(2));
	}
}
