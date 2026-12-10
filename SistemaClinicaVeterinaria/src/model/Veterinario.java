package model;

public class Veterinario extends Profissional{
	
	private String especialidade;

	public Veterinario(String nome, String registro, double valorHora, String especialidade) {
		super(nome, registro, valorHora);
		this.especialidade = especialidade;
	}

	public String getEspecialidade() {
		return especialidade;
	}

	public void setEspecialidade(String especialidade) {
		this.especialidade = especialidade;
	}
	
	
	@Override
	public int calcularValorAtendimento( int horas) {
		
		return super.calcularValorAtendimento(horas) + 80;
	} 
	
	@Override 
	public void exibirDados() {
		System.out.println("Nome: " +getNome());
		System.out.println("Registro: " +getRegistro());
		System.out.println("Valor hora: " +getValorHora());
		System.out.println("Valor Especialidade: " +especialidade);
		System.out.println("Valor do atendimento: " +calcularValorAtendimento(2));
	}

	
	
	
}
