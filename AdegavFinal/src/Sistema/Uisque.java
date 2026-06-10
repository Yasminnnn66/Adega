package Sistema;

public class Uisque extends Bebidas {

	private int idade;   // anos de maturacao
	private String tipo; 

	public Uisque(String nome, String tipo, int idade, String regiao, double preco, double teorAlcoolico, int qtdEstoque) {
		super(nome, regiao, preco, teorAlcoolico, qtdEstoque);
		this.tipo = tipo;
		this.idade = idade;
	}

	public int getIdade() {
		return idade;
	}

	public void setIdade(int idade) {
		this.idade = idade;
	}

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	@Override
	public void exibir() {
		System.out.println("  UISQUE " + getNome()
				+ " | Tipo: " + tipo
				+ " | Idade: " + idade + " anos"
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

	// coloquei para classifica pela idade de maturacao
	@Override
	public String classificarConsumo() {
		if (idade < 10) {
			return "Jovem e suave. Acessivel para iniciantes, agradavel com gelo ou misturado.";
		} else if (idade < 18) {
			return "Intenso e complexo. Encorpado, ideal para churrasco e noites frias.";
		} else {
			return "Premium e sofisticado. Experiencia rara para grandes apreciadores, puro e sem gelo.";
		}
	}
}
