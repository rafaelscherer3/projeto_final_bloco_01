package menu;

import java.util.Scanner;
import model.ProdutoInutil;

public class Menu {

	public static void main(String[] args) {

		Scanner leia = new Scanner(System.in);

		int opcao;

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
		System.out.println("|            5 - Perder Seu Tempo                     |");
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
			System.out.println("Cadastrar Produto\n\n");
			break;

		case 2:
			System.out.println("Listar Produtos\n\n");
			break;

		case 3:
			System.out.println("Atualizar Produto\n\n");
			break;

		case 4:
			System.out.println("Deletar Produto\n\n");
			break;
			
		case 5:
			System.out.println("Perder seu tempo\n\n");
			break;
			
		default:
			System.out.println("Opção inválida, tente novamente!\n");
			break;

		}

	}

	public static void sobre() {
		System.out.println("\fim do programa");
		
	}

}