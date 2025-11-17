package fag.objetos;

public class Musica {
	
	private String titulo;
	private int duracaoSeg;
	
	public Musica(String titulo, int duracaoSeg){
		setTitulo(titulo);
		setDuracaoSeg(duracaoSeg);
	}
	
	public void setTitulo(String titulo) {
		if(titulo != null && !titulo.isBlank()) {
			this.titulo=titulo;
		}
	}
	
	public void setDuracaoSeg(int duracaoSeg) {
		if(duracaoSeg > 0) {
			this.duracaoSeg=duracaoSeg;
		}
	}
	
	public String FormatarDuracao() {
		int min = duracaoSeg / 60;
		int seg = duracaoSeg % 60;
		return ("Duração " + min + ":"+ seg);
	}
	
	public String getTitulo() {
		return titulo;
	}
	
	
	
}
