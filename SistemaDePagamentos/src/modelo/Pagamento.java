package modelo;

public class Pagamento {
	private double valor;
	private String descricao;
	
	public Pagamento(double valor, String descricao) {
		super();
		this.valor = valor;
		this.descricao = descricao;
	}

	public double getValor() {
		return valor;
	}

	public void setValor(double valor) {
		this.valor = valor;
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}
	
	public double calcularValorFinal() {
		return valor;
	}
	
	public void exibirPagamento() {
		System.out.println("Descrição: " +descricao);
		System.out.println("Valor original: " +valor);
		System.out.println("Valor Final: " +calcularValorFinal());
	}
	
	
}
