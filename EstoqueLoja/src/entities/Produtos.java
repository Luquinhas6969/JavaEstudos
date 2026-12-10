package entities;


public class Produtos {
	private int code;
	private String nome;
	private double preco;
	private int quantEstoque;

	public Produtos(int code, String nome, double preco, int quantEstoque) {
		super();
		this.code = code;
		this.nome = nome;
		this.preco = preco;
		this.quantEstoque = quantEstoque;
	}

	public int getCode() {
		return code;
	}

	public void setCode(int code) {
		this.code = code;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public double getPreco() {
		return preco;
	}

	public void setPreco(double preco) {
		if (preco < 0) {
			System.out.println("ERRO!, o preço não pode ser negativo.");
			return;
		}
		this.preco = preco;
	}

	public int getQuantEstoque() {
		return quantEstoque;
	}

	public void setQuantEstoque(int quantEstoque) {
		if (quantEstoque < 0) {
			System.out.println("ERRO!, estoque não pode ser negativo.");
		}
		this.quantEstoque = quantEstoque;
	}

	public void adicionarEstoque(int quantEstoque) {
		this.quantEstoque += quantEstoque;
	}

	public void removerEstoque(int quantEstoque) {
		if(quantEstoque > 0) {
			this.quantEstoque -= quantEstoque;
		}
		
	}

	public double calcularValorEstoque() {
		return preco * quantEstoque;

	}

}
