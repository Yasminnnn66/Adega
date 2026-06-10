package Sistema;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {

		Scanner ler = new Scanner(System.in);
		GerenciadorAdega gerenciador = new GerenciadorAdega();

		int opcao;

		do {
			System.out.println();
			System.out.println("-------------------------------------------");
			System.out.println("|              ADEGA DO EDGAR             |");
			System.out.println("|-----------------------------------------|");
			System.out.println("|CADASTRO                                 |");
			System.out.println("| 1 - Cadastrar Vinho                     |");
			System.out.println("| 2 - Cadastrar Espumante                 |");
			System.out.println("| 3 - Cadastrar Uisque                    |");
			System.out.println("|CONSULTAS                                |");
			System.out.println("| 4 - Listar Todos os Produtos            |");
			System.out.println("| 5 - Buscar pelo Nome                    |");
			System.out.println("| 6 - Listar com Classificacao            |");
			System.out.println("| 7 - Listar por Tipo                     |");
			System.out.println("|ACOES                                    |");
			System.out.println("| 8 - Servir Bebida                       |");
			System.out.println("| 9 - Simular Jantar                      |");
			System.out.println("|EXTRAS                                   |");
			System.out.println("| 10 - Recomendacoes de Harmonizacao      |");
			System.out.println("|  0 - Sair                               |");
			System.out.println("|_________________________________________|");
			System.out.print("Escolha: ");
			opcao = ler.nextInt();
			ler.nextLine();

			switch (opcao) {
		    case 1:
		        gerenciador.cadastrarVinho(ler);
		        break;
		    case 2:
		        gerenciador.cadastrarEspumante(ler);
		        break;
		    case 3:
		        gerenciador.cadastrarUisque(ler);
		        break;
		    case 4:
		        gerenciador.listarTodos();
		        break;
		    case 5:
		        gerenciador.buscarPorNome(ler);
		        break;
		    case 6:
		        gerenciador.listarComClassificacao();
		        break;
		    case 7:
		        gerenciador.listarPorTipo(ler);
		        break;
		    case 8:
		        gerenciador.servirBebida(ler);
		        break;
		    case 9:
		        gerenciador.simularJantar(ler);
		        break;
		    case 10:
		        gerenciador.recomendarHarmonizacao();
		        break;
		    case 0:
		    	System.out.println("Sistema encerrado. Ate a proxima!");
		        break;
		    default:
		        System.out.println("Opcao invalida, tente novamente.");
		     }

        } while (opcao != 0);  

        ler.close();           
    }
}
		
	

