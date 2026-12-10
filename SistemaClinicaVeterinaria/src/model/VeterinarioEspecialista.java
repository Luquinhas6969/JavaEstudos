package model;

public class VeterinarioEspecialista extends Veterinario {
	
	private String adicionalEspecializacao;

	public VeterinarioEspecialista(String nome, String registro, double valorHora, String especialidade) {
		super(nome, registro, valorHora, especialidade);
		this.adicionalEspecializacao = adicionalEspecializacao;

	}

	public String getAdicionalEspecializacao() {
		return adicionalEspecializacao;
	}

	public void setAdicionalEspecializacao(String adicionalEspecializacao) {
		this.adicionalEspecializacao = adicionalEspecializacao;
	}
	@Override
	public int calcularValorAtendimento( int horas) {
		return super.calcularValorAtendimento(horas);
	}                   
	
	@Override 
	public void exibirDados() {
		System.out.println("Nome: " +getNome());
		System.out.println("Registro: " +getRegistro());
		System.out.println("Valor hora: " +getValorHora());
		System.out.println("Valor Especialidade: " +adicionalEspecializacao);
		System.out.println("Valor do atendimento: " +calcularValorAtendimento(2));
	}
	

}
