package Sistema;

public class Vinho extends Bebidas {

	private String tipo; 

	public Vinho(String nome, String tipo, String regiao, double preco, double teorAlcoolico, int qtdEstoque) {
		super(nome, regiao, preco, teorAlcoolico, qtdEstoque);
		this.tipo = tipo;
	}

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	@Override
	public void exibir() {
		System.out.println("  VINHO " + getNome()
				+ " | Tipo: " + tipo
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
			System.out.println("Estoque insuficiente para " + getNome() );
		}
	}

	@Override
	public String classificarConsumo() {
		if (tipo.equalsIgnoreCase("tinto")) {
			return "Encorpado e robusto. Ideal para carnes e massas em jantares formais.";
		} else if (tipo.equalsIgnoreCase("branco")) {
			return "Leve e refrescante. Harmoniza perfeitamente com peixes e aves.";
		} else {
			return "Versatil e equilibrado. Otimo para ocasioes casuais e petiscos.";
		}
	}
}
