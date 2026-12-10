package model;

public class Cachorro extends Animal {

	private String raca;

	public Cachorro(int codigo, String nome, int idade, double peso, PorteAnimal porte, String raca) {
		super(codigo, nome, idade, peso, porte);
		this.raca = raca;
	}

	public String getRaca() {
		return raca;
	}

	public void setRaca(String raca) {
		this.raca = raca;
	}

	@Override
	public double calcularConsulta() {

		if (getPorte() == PorteAnimal.PEQUENO) {
			return 100.0;
		} else if (getPorte() == PorteAnimal.MEDIO) {
			return 120.00;
		} else {
			return 150.0;
		}
	}

	@Override
	public String toString() {
		return super.toString() + "[raca=" + raca + "]";
	}

}
