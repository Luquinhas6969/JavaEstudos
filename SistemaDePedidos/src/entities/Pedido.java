package entities;

public class Pedido {
	private int numero;
	private Cliente cliente;
	private ItemPedido[] itens;
	private int quantidadeItens;

	public Pedido(int numero, Cliente cliente) {
		super();
		this.numero = numero;
		this.cliente = cliente;
		this.itens = new ItemPedido[10];
		this.quantidadeItens = 0;
	}

	public int getNumero() {
		return numero;
	}

	public void setNumero(int numero) {
		this.numero = numero;
	}

	public Cliente getCliente() {
		return cliente;
	}

	public void setCliente(Cliente cliente) {
		this.cliente = cliente;
	}

	public ItemPedido[] getItens() {
		return itens;
	}

	public void setItens(ItemPedido[] itens) {
		this.itens = itens;
	}

	public void adicionarItem(ItemPedido item) {

		if (quantidadeItens < 10) {
			itens[quantidadeItens] = item;
			quantidadeItens++;

		}
	}

	public double calcularTotal() {
		double total = 0.0;
		System.out.println("Calculando Total...");

		for (int i = 0; i < quantidadeItens; i++) {
			total += itens[i].calcularSubtotal();

		}
		return total;
	}

	public void exibirPedido() {
		System.out.println("Cliente: " + cliente.getNome());
		for (int i = 0; i < quantidadeItens; i++) {
			System.out.println("Itens:" + itens[i].getProduto().getNome());
			System.out.println("Quantidade: " + itens[i].getQuantidade());
			System.out.println("Total: " + itens[i].calcularSubtotal());
		}
		System.out.println("Total: " + calcularTotal());

	}
}
