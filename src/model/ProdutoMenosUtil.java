package model;

public class ProdutoMenosUtil extends Produto {

	private String nivelEnganacao;

	public ProdutoMenosUtil(int id, String nome, float preco, int estoque, int categoria,
			String nivelEnganacao) {

		super(id, nome, preco, estoque, categoria);
		this.nivelEnganacao = nivelEnganacao;
	}

	public String getNivelEnganacao() {
		return nivelEnganacao;
	}

	public void setNivelEnganacao(String nivelEnganacao) {
		this.nivelEnganacao = nivelEnganacao;
	}

	@Override
	public void visualizar() {
		super.visualizar();
		System.out.println("Nível de enganação: " + this.nivelEnganacao);
	}

}