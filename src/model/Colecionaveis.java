package model;

public class Colecionaveis extends Produto {

	private String material;
	private String raridade;

	public Colecionaveis(int id, String nome, float preco, int estoque, int categoria,
			String material, String raridade) {

		super(id, nome, preco, estoque, categoria);
		this.material = material;
		this.raridade = raridade;
	}

	public String getMaterial() {
		return material;
	}

	public void setMaterial(String material) {
		this.material = material;
	}

	public String getRaridade() {
		return raridade;
	}

	public void setRaridade(String raridade) {
		this.raridade = raridade;
	}

	@Override
	public void visualizar() {
		super.visualizar();
		System.out.println("Material: " + this.material);
		System.out.println("Raridade: " + this.raridade);
	}

}