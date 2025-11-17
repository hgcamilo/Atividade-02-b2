package fag.objetos;

public class Temperatura {
	
	private double celsius;
	
	public Temperatura(double celsius) {
		setCelsius(celsius);
		
	}
	
	public void setCelsius(double celsius) {
		if(celsius > -273.15) {
			this.celsius=celsius;
		}
	}
	
	public double getCelsius() {
		return celsius;
	}
	
	public double paraFah(double celsius) {
		return (celsius * 9/5) + 32;
	}
	
	public double paraKel() {
		return celsius+273.15;
	}
	
	
}
