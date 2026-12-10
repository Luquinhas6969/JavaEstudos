package app;

import entities.Cliente;
import entities.ItemPedido;
import entities.Pedido;
import entities.Produto;

public class Principal {
	public static void main(String[] args) {

		Cliente c1 = new Cliente("Brenda", 67);

		Produto p1 = new Produto(22, "Banana", 10);
		Produto p2 = new Produto(33, "Maçã", 8);
		Produto p3 = new Produto(44, "Uva", 5);

		ItemPedido itemPedido = new ItemPedido(p1, 2);
		ItemPedido itemPedido2 = new ItemPedido(p2, 4);
		ItemPedido itemPedido3 = new ItemPedido(p3, 8);

		Pedido p = new Pedido(67, c1);

		p.adicionarItem(itemPedido3);
		p.adicionarItem(itemPedido2);
		p.adicionarItem(itemPedido);
		
		p.exibirPedido();

	}
}
