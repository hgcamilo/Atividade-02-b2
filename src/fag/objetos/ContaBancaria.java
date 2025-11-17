package fag.objetos;

public class ContaBancaria {
	private String titular;
	private double saldo;

	public void setTitular(String titular) {
		if(titular != null && !titular.isBlank()) {
			this.titular=titular;
		}
	}
	
	public String getTitular() {
		return titular;
	}
	
	
	public double getSaldo() {
		return saldo;
	}
	
	public void depositar(double valor) {
		if(valor > 0) {
			this.saldo += valor;
		}
	}
	
	public void sacar(double valor) {
		if(valor > 0 && valor <= saldo) {
			this.saldo -= valor;
		}else {
				System.out.println("Saldo Insuficiente.");
			}
	}
}
