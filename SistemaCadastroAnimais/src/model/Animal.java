package model;

import java.util.Objects;

public abstract class Animal implements Atendimento, Comparable<Animal> {

	private int codigo;
	private String nome;
	private int idade;
	private double peso;
	private PorteAnimal porte;

	public Animal(int codigo, String nome, int idade, double peso, PorteAnimal porte) {
		super();
		this.codigo = codigo;
		this.nome = nome;
		this.idade = idade;
		this.peso = peso;
		this.porte = porte;
	}

	public int getCodigo() {
		return codigo;
	}

	public void setCodigo(int codigo) {
		this.codigo = codigo;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public int getIdade() {
		return idade;
	}

	public void setIdade(int idade) {
		this.idade = idade;
	}

	public double getPeso() {
		return peso;
	}

	public void setPeso(double peso) {
		this.peso = peso;
	}

	public PorteAnimal getPorte() {
		return porte;
	}

	public void setPorte(PorteAnimal porte) {
		this.porte = porte;
	}

	@Override
	public int hashCode() {
		return Objects.hash(Integer.valueOf(codigo));
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Animal other = (Animal) obj;
		return codigo == other.codigo;
	}

	@Override
	public String toString() {
		return "Animal [codigo=" + codigo + ", nome=" + nome + ", idade=" + idade + ", peso=" + peso + ", porte="
				+ porte + "]";
	}
	
	@Override
	public int compareTo(Animal outro) {
		 return this.nome.compareToIgnoreCase(outro.getNome());
	}

}

