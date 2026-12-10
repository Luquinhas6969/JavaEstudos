package model;

public class AuxiliarVeterinario extends Profissional {

	public AuxiliarVeterinario(String nome, String registro, double valorHora) {
		super(nome, registro, valorHora);
	}
	
	@Override 
	public int calcularValorAtendimento( int horas) {
		return (int) (super.calcularValorAtendimento(horas) * 0.20);
	}  
	
	
	public void exibirDados() {
		System.out.println("Nome: " +getNome());
		System.out.println("Registro: " +getRegistro());
		System.out.println("Valor hora: " +getValorHora());
		System.out.println("Valor do atendimento: " +calcularValorAtendimento(2));
	}

}
