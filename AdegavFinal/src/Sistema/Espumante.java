package Sistema;

public class Espumante extends Bebidas {

	private String classificacao; 

	public Espumante(String nome, String classificacao, String regiao, double preco, double teorAlcoolico, int qtdEstoque) {
		super(nome, regiao, preco, teorAlcoolico, qtdEstoque);
		this.classificacao = classificacao;
	}

	public String getClassificacao() {
		return classificacao;
	}

	public void setClassificacao(String classificacao) {
		this.classificacao = classificacao;
	}

	@Override
	public void exibir() {
		System.out.println("  ESPUMANTE " + getNome()
				+ " | Classificacao: " + classificacao
				+ " | Regiao: " + getRegiao()
				+ " | Teor: " + getTeorAlcoolico() + "%"
				+ " | Estoque: " + getQtdEstoque()
				+ " | Preco: R$ " + String.format("%.2f", getPreco()));
	}

	@Override
	public void servir() {
		if (getQtdEstoque() > 0) {
			setQtdEstoque(getQtdEstoque() - 1);
			System.out.println("Uma garrafa de " + getNome() + " foi servida! Estoque restante: " + getQtdEstoque());
		} else {
			System.out.println("Estoque insuficiente para " + getNome() + ".");
		}
	}

	@Override
	public String classificarConsumo() {
		if (classificacao.equalsIgnoreCase("brut")) {
			return "Seco e elegante. Perfeito para frutos do mar, aperitivos e celebracoes sofisticadas.";
		} else if (classificacao.equalsIgnoreCase("demi-sec")) {
			return "Levemente adocicado. Ideal para sobremesas e festas casuais.";
		} else {
			return "Espumante festivo. Otimo para brindes e eventos especiais.";
		}
	}
}
