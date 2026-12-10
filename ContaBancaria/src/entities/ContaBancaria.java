package entities;

public class ContaBancaria {
	private int numero;
	private String titular;
	private double saldo;

	public double depositar(double valor) {
		if (valor > 0) {
			saldo += valor;
		} else {
			System.out.println("Não aceitamos valores negativos.");
		}
		return saldo;
	}

	public double transferir(ContaBancaria destino, double valor) {
		if (valor <= saldo) {
			saldo -= valor;
			destino.saldo += valor;
		}
		return valor;

	}

	public void exibirDados() {
		System.out.println("Número: " + numero);
		System.out.println("Titular: " + titular);
		System.out.println("Saldo: " + saldo);
	}

	public double sacar(double valor) {
		if (valor <= saldo) {
			saldo -= valor;
		} else {
			System.out.println("Saldo insuficiente!");
		}
		return saldo;
	}

	public int getNumero() {
		return numero;
	}

	public void setNumero(int numero) {
		this.numero = numero;
	}

	public String getTitular() {
		return titular;
	}

	public void setTitular(String titular) {
		this.titular = titular;
	}

	public double getSaldo() {
		return saldo;
	}

	public void setSaldo(double saldo) {
		this.saldo = saldo;
	}

}
