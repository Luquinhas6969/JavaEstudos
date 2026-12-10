package modelo;

public class PagamentoBoleto extends Pagamento {

	public PagamentoBoleto(double valor, String descricao) {
		super(valor, descricao);
	}
	@Override
	public double calcularValorFinal() {
		return super.calcularValorFinal() * 0.95 ;
	}
	
	@Override
	public void exibirPagamento() {
		System.out.println("Descrição: " +getDescricao());
		System.out.println("Valor original: " +getValor());
		System.out.println("Valor Final: " +calcularValorFinal());
	}

}
