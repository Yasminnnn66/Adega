package Sistema;

import java.util.ArrayList;
import java.util.Scanner;

public class GerenciadorAdega {

	private ArrayList<Bebidas> adega = new ArrayList<>();


	public void cadastrarVinho(Scanner ler) {
		System.out.println("\nCadastrar Vinho");
		System.out.print("Nome: ");
		String nome = ler.nextLine();
		System.out.print("Tipo (tinto/branco/rose): ");
		String tipo = ler.nextLine();
		System.out.print("Regiao: ");
		String regiao = ler.nextLine();
		System.out.print("Preco: ");
		double preco = ler.nextDouble();
		System.out.print("Teor alcoolico (%): ");
		double teor = ler.nextDouble();
		System.out.print("Quantidade em estoque: ");
		int qtd = ler.nextInt();
		ler.nextLine();

		if (nome.isEmpty() || tipo.isEmpty() || regiao.isEmpty()) {
			System.out.println("Não permitido Campos vazios!");
			return;
		}

		if (preco < 0 || qtd < 0) {
			System.out.println("Preco e quantidade nao podem ser negativos! Cadastro cancelado.");
			return;
		}

		adega.add(new Vinho(nome, tipo, regiao, preco, teor, qtd));
		System.out.println("Vinho " + nome + " cadastrado com sucesso!");
	}

	public void cadastrarEspumante(Scanner ler) {
		System.out.println("\nCadastrar Espumante");
		System.out.print("Nome: ");
		String nome = ler.nextLine();
		System.out.print("Classificacao (brut/demi-sec): ");
		String classificacao = ler.nextLine();
		System.out.print("Regiao: ");
		String regiao = ler.nextLine();
		System.out.print("Preco: ");
		double preco = ler.nextDouble();
		System.out.print("Teor alcoolico (%): ");
		double teor = ler.nextDouble();
		System.out.print("Quantidade em estoque: ");
		int qtd = ler.nextInt();
		ler.nextLine();

		if (nome.isEmpty() || classificacao.isEmpty() || regiao.isEmpty()) {
			System.out.println("Não permitido Campos vazios!");
			return;
		}

		if (preco < 0 || qtd < 0) {
			System.out.println("Preco e quantidade nao podem ser negativos! Cadastro cancelado.");
			return;
		}

		adega.add(new Espumante(nome, classificacao, regiao, preco, teor, qtd));
		System.out.println("Espumante " + nome + " cadastrado com sucesso!");
	}

	public void cadastrarUisque(Scanner ler) {
		System.out.println("\nCadastrar Uisque");
		System.out.print("Nome: ");
		String nome = ler.nextLine();
		System.out.print("Tipo (puro malte/single malt/blended malt): ");
		String tipo = ler.nextLine();
		System.out.print("Idade (anos de maturacao): ");
		int idade = ler.nextInt();
		ler.nextLine();
		System.out.print("Regiao: ");
		String regiao = ler.nextLine();
		System.out.print("Preco: ");
		double preco = ler.nextDouble();
		System.out.print("Teor alcoolico (%): ");
		double teor = ler.nextDouble();
		System.out.print("Quantidade em estoque: ");
		int qtd = ler.nextInt();
		ler.nextLine();

		if (nome.isEmpty() || tipo.isEmpty() || regiao.isEmpty()) {
			System.out.println("Não permitido Campos vazios!");
			return;
		}

		if (preco < 0 || qtd < 0) {
			System.out.println("Preco e quantidade nao podem ser negativos! Cadastro cancelado.");
			return;
		}

		adega.add(new Uisque(nome, tipo, idade, regiao, preco, teor, qtd));
		System.out.println("Uisque " + nome + " cadastrado com sucesso!");
	}


	public void listarTodos() {
		System.out.println("\nTodos os Produtos da Adega");
		if (adega.isEmpty()) {
			System.out.println("Adega vazia.");
			return;
		}
		for (int i = 0; i < adega.size(); i++) {
			System.out.print("[" + i + "] ");
			adega.get(i).exibir();
		}
	}

	

	public void buscarPorNome(Scanner ler) {
		System.out.println("\nBuscar pelo Nome");

		if (adega.isEmpty()) {
			System.out.println("Adega vazia.");
			return;
		}

		System.out.print("Nome a buscar: ");
		String nomeBusca = ler.nextLine().toLowerCase();

		boolean encontrou = false;
		for (Bebidas b : adega) {
			if (b.getNome().toLowerCase().contains(nomeBusca)) {
				b.exibir();
				encontrou = true;
			}
		}
		if (!encontrou) {
			System.out.println("Nenhuma bebida encontrada com esse nome.");
		}
	}

	

	public void servirBebida(Scanner ler) {
		System.out.println("\nServir Bebida");

		if (adega.isEmpty()) {
			System.out.println("Adega vazia.");
			return;
		}

		System.out.print("Nome da bebida a servir: ");
		String nomeBusca = ler.nextLine().toLowerCase();

		boolean encontrou = false;
		for (Bebidas b : adega) {
			if (b.getNome().toLowerCase().contains(nomeBusca)) {
				b.servir();
				encontrou = true;
				break;
			}
		}
		if (!encontrou) {
			System.out.println("Bebida nao encontrada.");
		}
	}


	public void listarComClassificacao() {
		System.out.println("\nListagem com Classificacao de Consumo");
		if (adega.isEmpty()) {
			System.out.println("Adega vazia.");
			return;
		}
		for (Bebidas b : adega) {
			b.exibir();
			System.out.println("Consumo: " + b.classificarConsumo());
			System.out.println();
		}
	}



	public void simularJantar(Scanner ler) {
		System.out.println("\nSimular Jantar");
		System.out.print("Numero de convidados: ");
		int convidados = ler.nextInt();
		ler.nextLine();

		if (convidados <= 0) {
			System.out.println("Numero de convidados deve ser maior que zero!");
			return;
		}

		System.out.println("Tipo de prato principal:");
		System.out.println("1 - Carne");
		System.out.println("2 - Massa");
		System.out.println("3 - Frutos do mar");
		System.out.println("4 - Ave");
		System.out.println("5 - Churrasco");
		System.out.print("Escolha: ");
		int prato = ler.nextInt();
		ler.nextLine();

		String nomePrato = "";
		String bebidaSugerida = "";
		String tipoSugerido = "";
		int garrafas = 0;

		if (prato == 1) {
			nomePrato = "Carne";
			bebidaSugerida = "Vinho";
			tipoSugerido = "tinto";
			garrafas = (int) Math.ceil(convidados / 2.0);
		} else if (prato == 2) {
			nomePrato = "Massa";
			bebidaSugerida = "Vinho";
			tipoSugerido = "tinto ou branco";
			garrafas = convidados;
		} else if (prato == 3) {
			nomePrato = "Frutos do mar";
			bebidaSugerida = "Espumante";
			tipoSugerido = "brut";
			garrafas = (int) Math.ceil(convidados / 3.0);
		} else if (prato == 4) {
			nomePrato = "Ave";
			bebidaSugerida = "Vinho";
			tipoSugerido = "branco";
			garrafas = convidados;
		} else if (prato == 5) {
			nomePrato = "Churrasco";
			bebidaSugerida = "Uisque";
			tipoSugerido = "puro malte ou single malt";
			garrafas = (int) Math.ceil(convidados / 6.0);
		} else {
			System.out.println("Tipo de prato invalido.");
			return;
		}

		System.out.println("\nRecomendações para o seu jantar :)");
		System.out.println("Prato: " + nomePrato);
		System.out.println("Convidados: " + convidados);
		System.out.println("Bebida recomendada: " + bebidaSugerida + " (" + tipoSugerido + ")");
		System.out.println("Quantidade sugerida: " + garrafas + " garrafa(s)");

		System.out.println("\nBebidas disponiveis na adega para este jantar:");
		boolean achouNaAdega = false;

		for (Bebidas b : adega) {
			if (b instanceof Vinho && bebidaSugerida.equals("Vinho")) {
				Vinho v = (Vinho) b;
				if (tipoSugerido.contains(v.getTipo().toLowerCase())) {
					b.exibir();
					System.out.println("|" + b.classificarConsumo());
					achouNaAdega = true;
				}
			} else if (b instanceof Espumante && bebidaSugerida.equals("Espumante")) {
				Espumante e = (Espumante) b;
				if (e.getClassificacao().equalsIgnoreCase("brut")) {
					b.exibir();
					System.out.println("|" + b.classificarConsumo());
					achouNaAdega = true;
				}
			} else if (b instanceof Uisque && bebidaSugerida.equals("Uisque")) {
				Uisque u = (Uisque) b;
				if (u.getTipo().toLowerCase().contains("malte")) {
					b.exibir();
					System.out.println("|" + b.classificarConsumo());
					achouNaAdega = true;
				}
			}
		}
		if (!achouNaAdega) {
			System.out.println("Nenhuma bebida compativel encontrada no estoque.");
		}
	
	}


//Funcionalidade 2
	public void listarPorTipo(Scanner ler) {
		System.out.println("\nListar por Tipo");

		if (adega.isEmpty()) {
			System.out.println("Adega vazia");
			return;
		}

		System.out.println("1 - Vinhos");
		System.out.println("2 - Espumantes");
		System.out.println("3 - Uisques");
		System.out.print("Escolha: ");
		int tipo = ler.nextInt();
		ler.nextLine();

		boolean encontrou = false;
		for (Bebidas b : adega) {
			if (tipo == 1 && b instanceof Vinho) {
				b.exibir();
				encontrou = true;
			} else if (tipo == 2 && b instanceof Espumante) {
				b.exibir();
				encontrou = true;
			} else if (tipo == 3 && b instanceof Uisque) {
				b.exibir();
				encontrou = true;
			}
		}
		if (!encontrou) {
			System.out.println("Nenhuma bebida desse tipo cadastrada.");
		}
	}


//funcionalidade 9
	public void recomendarHarmonizacao() {
		System.out.println("\nRecomendacoes de Harmonizacao");
		if (adega.isEmpty()) {
			System.out.println("Adega vazia.");
			return;
		}

		for (Bebidas b : adega) {
			b.exibir();
			if (b instanceof Vinho) {
				Vinho v = (Vinho) b;
				if (v.getTipo().equalsIgnoreCase("tinto")) {
					System.out.println("Harmoniza com: Carnes vermelhas, massas, queijos curados.");
				} else if (v.getTipo().equalsIgnoreCase("branco")) {
					System.out.println("Harmoniza com: Frango, peixes, frutos do mar, saladas.");
				} else {
					System.out.println("Harmoniza com: Petiscos, frios, pratos leves.");
				}
			} else if (b instanceof Espumante) {
				Espumante e = (Espumante) b;
				if (e.getClassificacao().equalsIgnoreCase("brut")) {
					System.out.println("Harmoniza com: Ostras, camarao, sushi, aperitivos.");
				} else {
					System.out.println("Harmoniza com: Frutas, sobremesas, bolos.");
				}
			} else if (b instanceof Uisque) {
				System.out.println("Harmoniza com: Churrasco, carnes defumadas, chocolates amargos.");
			}
			System.out.println();
		}
	}
}
