package modelo;

public class Vendendor extends Funcionario {
	private int totalVenda;
	private double percentualComissao;
	
	public int getTotalVenda() {
		return totalVenda;
	}
	public void setTotalVenda(int totalVenda) {
		this.totalVenda = totalVenda;
	}
	public double getPercentualComissao() {
		return percentualComissao;
	}
	public void setPercentualComissao(double percentualComissao) {
		this.percentualComissao = percentualComissao;
	}
	
	public Vendendor(String nome, String cpf, double salarioBase,int totalVenda,double percentualComissao ) {
		super(nome, cpf, salarioBase);
		this.totalVenda = totalVenda;
		this.percentualComissao = percentualComissao;
	}
	
	@Override
	public double calcularSalario() {
		return super.calcularSalario() + (totalVenda * (percentualComissao /100.0)  );
	}
	
	@Override
	public void exibirDados() {
		super.exibirDados();
		System.out.println("Total de vendas: " +totalVenda);
		System.out.println("Percentual de Comissao" +percentualComissao);
		System.out.println("Salario: " +calcularSalario());
	}
	
	 
}
