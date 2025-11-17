package fag.objetos;

public class Funcionario {
	private String nome;
	private double salario;
	
	public void setNome(String nome) {
		if(nome != null && !nome.isBlank()) {
			this.nome=nome;
		}
	}
	
	public String getNome() {
		return nome;
	}
	
	public void setSalario(double salario) {
		if(salario >= 0) {
			this.salario=salario;
		}
	}
	
	public double getSalario() {
		return salario;
	}
	
	
	public double aumentarSalario(double percentual) {
		percentual = salario * (1+percentual/100);
		return percentual;
	}
	
}
