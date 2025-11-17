package fag.objetos;

public class Pessoa {
	
	private String nome;
	private double peso;
	private double altura;
	
	//public Pessoa(String nome, double peso, double altura){
		//setNome(nome);
		//setPeso(peso);
		//setAltura(altura);
	//}
	
	public void setNome(String nome) {
		if(nome != null && !nome.isBlank()){
			this.nome=nome;
		}
	}
	
	public void setPeso(double peso) {
		if(peso > 0) {
			this.peso=peso;
		}
	}
	
	public void setAltura(double altura) {
		if(altura > 0) {
			this.altura=altura;
		}
	}
	
	public String getNome() {
		return nome;
	}
	
	public double getPeso() {
		return peso;
	}
	
	public double getAltura() {
		return altura;
	}
	
	public double calcularIMC(double peso, double altura) {
		double imc = peso / (altura*altura);
		return imc;
	}
	
	public String classificacaoIMC(double imc) {
		String clas = null;
		//professor aqui se nao coloco os numero para as classificacoes tlgd...
		if(imc <= 18.5) {
			clas = "Abaixo do peso";
		}else if(imc > 18.5 && imc < 25){
			clas = "Peso normal";
		}else if(imc >= 25 && imc < 30) {
			clas = "Sobre peso";
		}else if(imc >= 30 && imc < 35) {
			clas = "Obesidade grau 1";
		}else if(imc <= 35 && imc < 40) {
			clas = "Obesidade grau 2";
		}else if (imc <= 40) {
			clas = "Obesidade grau 3";
		}
		
		
		return clas;
	}
	
}
