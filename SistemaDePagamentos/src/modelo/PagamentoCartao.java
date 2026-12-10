package modelo;

public class PagamentoCartao extends Pagamento {

	public PagamentoCartao(double valor, String descricao) {
		super(valor, descricao);
	}
	
	@Override
	public double calcularValorFinal() {
		return super.calcularValorFinal() * 1.05 ;
	}
	
	@Override
	public void exibirPagamento() {
		System.out.println("Descrição: " +getDescricao());
		System.out.println("Valor original: " +getValor());
		System.out.println("Valor Final: " +calcularValorFinal());
	}

	
}
