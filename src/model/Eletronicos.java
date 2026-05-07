package model;

public class Eletronicos extends Produto {

	private String marca;
	private String garantia;

	public Eletronicos(int id, String nome, float preco, int estoque, int categoria,
			String marca, String garantia) {

		super(id, nome, preco, estoque, categoria);
		this.marca = marca;
		this.garantia = garantia;
	}

	public String getMarca() {
		return marca;
	}

	public void setMarca(String marca) {
		this.marca = marca;
	}

	public String getGarantia() {
		return garantia;
	}

	public void setGarantia(String garantia) {
		this.garantia = garantia;
	}

	@Override
	public void visualizar() {
		super.visualizar();
		System.out.println("Marca: " + this.marca);
		System.out.println("Garantia: " + this.garantia);
	}

}