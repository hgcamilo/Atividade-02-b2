package fag.objetos;

public class BicicletaAlugada {
	
	private int horas;
	private double valorhora;
	
	public BicicletaAlugada(int horas, double valorhora) {
		setHoras(horas);
		setValorHora(valorhora);
	}
	
	public void setHoras(int horas) {
		if(horas >= 1) {
			this.horas=horas;
		}
	}
	
	public void setValorHora(double valorhora) {
		if(valorhora > 0) {
			this.valorhora=valorhora;
		}
	}
	
	public int getHoras() {
		return horas;
	}
	
	public double getValorHora() {
		return valorhora;
	}
	
	public double CalcularValor() {
		return horas * valorhora;
	}
	
}
