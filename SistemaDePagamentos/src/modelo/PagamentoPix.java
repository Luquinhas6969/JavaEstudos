package modelo;

public class PagamentoPix extends Pagamento {

	public PagamentoPix(double valor, String descricao) {
		super(valor, descricao);
	}
	
	@Override
	public double calcularValorFinal() {
		return super.calcularValorFinal() * 0.90 ;
	}
	
	@Override
	public void exibirPagamento() {
		System.out.println("Descrição: " +getDescricao());
		System.out.println("Valor original: " +getValor());
		System.out.println("Valor Final: " +calcularValorFinal());
	}
	
}
