package model;

public class Gato extends Animal {

	private boolean castrado;

	public Gato(int codigo, String nome, int idade, double peso, PorteAnimal porte, boolean castrado) {
		super(codigo, nome, idade, peso, porte);
		this.castrado = castrado;
	}

	public boolean isCastrado() {
		return castrado;
	}

	public void setCastrado(boolean castrado) {
		this.castrado = castrado;
	}

	@Override
	public double calcularConsulta() {
		return 90.0;
	}

	@Override
	public String toString() {
		return super.toString() + "[castrado= " + castrado + "]";
	}

}
