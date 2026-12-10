package app;

import modelo.Pagamento;
import modelo.PagamentoBoleto;
import modelo.PagamentoCartao;
import modelo.PagamentoPix;

public class Main {
	
	public static void main(String[]args) {
		
		Pagamento[] pg = new Pagamento[6];
		
		PagamentoPix pix = new PagamentoPix(100, "Aposta na betano");
		PagamentoCartao cartao = new PagamentoCartao(230, "Restaurante do Motel");
		PagamentoBoleto boleto = new PagamentoBoleto(112, "Internet");
		
		PagamentoPix pix2 = new PagamentoPix(1200, "Trasnferencia para mãe");
		PagamentoCartao cartao2 = new PagamentoCartao(900, "Conserto Moto");
		PagamentoBoleto boleto2 = new PagamentoBoleto(70, "Diamante no FreeFire");
		
		
		pg[0] = pix;
		pg[1] = pix2;
		pg[2] = boleto;
		pg[3] = boleto2;
		pg[4] = cartao;
		pg[5] = cartao2;
		
		for(Pagamento p : pg) {
			p.exibirPagamento();
			System.out.println("");
		}
				
	}
}
