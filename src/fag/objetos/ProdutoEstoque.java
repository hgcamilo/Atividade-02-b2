package fag.objetos;

public class ProdutoEstoque {
	
	private String nome;
	private int quantidade;
	
	public ProdutoEstoque(String nome, int quantidade) {
		setNome(nome);
		setQuantidade(quantidade);
	}
	
	public void setNome(String nome) {
		if(nome != null && !nome.isBlank()) {
			this.nome=nome;
		}
	}
	
	public void setQuantidade(int quantidade) {
		if(quantidade >= 0) {
			this.quantidade=quantidade;
		}
	}
	
	public String getNome() {
		return nome;
	}
	
	public int getQuantidade() {
		return quantidade;
	}
	
	public int adicionarEstoque(int number) {
		
		return quantidade = quantidade+number;
	}
	
	public int removerEstoque(int number) {
		return quantidade = quantidade-number;
	}
}
