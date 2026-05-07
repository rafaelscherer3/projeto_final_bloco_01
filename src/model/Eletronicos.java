package model;

public class Eletronicos extends Produto {

	private String nivelInutilidade;

	public Eletronicos(int id, String nome, float preco, int estoque, int categoria,
			String nivelInutilidade) {

		super(id, nome, preco, estoque, categoria);
		this.nivelInutilidade = nivelInutilidade;
	}

	public String getNivelInutilidade() {
		return nivelInutilidade;
	}

	public void setNivelInutilidade(String nivelInutilidade) {
		this.nivelInutilidade = nivelInutilidade;
	}

	@Override
	public void visualizar() {
		super.visualizar();
		System.out.println("Nível de inutilidade: " + this.nivelInutilidade);
	}

}