package menu;

import java.util.Scanner;

import model.Eletronicos;
import controller.ProdutoController;

public class Menu {

	public static void main(String[] args) {

		Scanner leia = new Scanner(System.in);
		
		ProdutoController produtos = new ProdutoController();

		int opcao = -1;

		while(opcao != 0) {
		

		System.out.println("_______________________________________________________");
		System.out.println("|                                                     |");
		System.out.println("|                 MERCADO inUTILIDADES                  |");
		System.out.println("|                                                     |");
		System.out.println("|                                                     |");
		System.out.println("_______________________________________________________");
		System.out.println("|                                                     |");
		System.out.println("|            1 - Cadastrar Produto                    |");
		System.out.println("|            2 - Listar Produtos                      |");
		System.out.println("|            3 - Atualizar Produto                    |");
		System.out.println("|            4 - Deletar Produto                      |");
		System.out.println("|            0 - Sair                                 |");
		System.out.println("|                                                     |");
		System.out.println("_______________________________________________________");
		System.out.println("Digite a opção desejada:                               ");
		System.out.println("                                                       ");

		opcao = leia.nextInt();

		if (opcao == 0) {
			System.out.println("\nMercado Utilidades- Volte sempre para desperdiçar dinheiro!");
			sobre();
			leia.close();
			System.exit(0);

		}

		switch (opcao) {
		case 1:

			System.out.println("Cadastrar Produto\n");

			System.out.println("Digite o ID do produto: ");
			int id = leia.nextInt();
			leia.nextLine();

			System.out.println("Digite o nome do produto: ");
			String nome = leia.nextLine();

			System.out.println("Digite o preço do produto: ");
			float preco = leia.nextFloat();

			System.out.println("Digite o estoque do produto: ");
			int estoque = leia.nextInt();
			leia.nextLine();

			System.out.println("Digite a categoria do produto: ");
			int categoria = leia.nextInt();
			leia.nextLine();

			System.out.println("Digite a marca do produto: ");
			String marca = leia.nextLine();

			System.out.println("Digite a garantia do produto: ");
			String garantia = leia.nextLine();

			Eletronicos p1 = new Eletronicos(
					id,
					nome,
					preco,
					estoque,
					categoria,
					marca,
					garantia
			);

			produtos.cadastrar(p1);

			break;

		case 2:
			produtos.listarTodos();
			break;

		case 3:
			System.out.println("Digite o ID do produto: ");
			int idAtualizar = leia.nextInt();
			leia.nextLine();

			System.out.println("Digite o novo nome: ");
			String nomeNovo = leia.nextLine();

			System.out.println("Digite o novo preço: ");
			float precoNovo = leia.nextFloat();

			System.out.println("Digite o novo estoque: ");
			int estoqueNovo = leia.nextInt();
			leia.nextLine();

			System.out.println("Digite a nova categoria: ");
			int categoriaNova = leia.nextInt();
			leia.nextLine();

			System.out.println("Digite a marca: ");
			String marcaNova = leia.nextLine();

			System.out.println("Digite a garantia: ");
			String garantiaNova = leia.nextLine();

			Eletronicos produtoAtualizado = new Eletronicos(
					idAtualizar,
					nomeNovo,
					precoNovo,
					estoqueNovo,
					categoriaNova,
					marcaNova,
					garantiaNova
			);

			produtos.atualizar(produtoAtualizado);

			break;
			

		case 4:
			System.out.println("Digite o ID do produto que deseja deletar: ");
			int idDeletar = leia.nextInt();

			produtos.deletar(idDeletar);

			break;
			
		case 5:

			System.out.println("Digite o ID do produto: ");
			int idBusca = leia.nextInt();

			produtos.procurarPorId(idBusca);

			break;
			
		default:
			System.out.println("Opção inválida, tente novamente!\n");
			break;

		}
		}

	}

	public static void sobre() {
		System.out.println("Fim do programa");
		
	}

}