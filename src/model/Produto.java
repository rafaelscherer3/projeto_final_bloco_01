package model;

public abstract class Produto {

	private int id;
	private String nome;
	private float preco;
	private int estoque;
	private int categoria;

	public Produto(int id, String nome, float preco, int estoque, int categoria) {
		this.id = id;
		this.nome = nome;
		this.preco = preco;
		this.estoque = estoque;
		this.categoria = categoria;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public float getPreco() {
		return preco;
	}

	public void setPreco(float preco) {
		this.preco = preco;
	}

	public int getEstoque() {
		return estoque;
	}

	public void setEstoque(int estoque) {
		this.estoque = estoque;
	}

	public int getCategoria() {
		return categoria;
	}

	public void setCategoria(int categoria) {
		this.categoria = categoria;
	}

	public void visualizar() {

		String categoria = "";

		switch(this.categoria) {
		case 1:
			categoria = "Tecnologia Duvidosa";
			break;
		case 2:
			categoria = "Luxo Inútil";
			break;
		case 3:
			categoria = "Produto Questionável";
			break;
		}

		System.out.println("\n************************");
		System.out.println("Dados do Produto");
		System.out.println("************************");
		System.out.println("ID: " + this.id);
		System.out.println("Nome: " + this.nome);
		System.out.println("Preço: " + this.preco);
		System.out.println("Estoque: " + this.estoque);
		System.out.println("Categoria: " + categoria);
	}

}