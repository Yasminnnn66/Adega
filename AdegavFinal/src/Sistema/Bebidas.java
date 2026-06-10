package Sistema;

public abstract class Bebidas {

	private String nome;
	private String regiao;
	private double preco;
	private double teorAlcoolico;
	private int qtdEstoque;

	public Bebidas(String nome, String regiao, double preco, double teorAlcoolico, int qtdEstoque) {
		this.nome = nome;
		this.regiao = regiao;
		this.teorAlcoolico = teorAlcoolico;
		setPreco(preco);           
		setQtdEstoque(qtdEstoque); 
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getRegiao() {
		return regiao;
	}

	public void setRegiao(String regiao) {
		this.regiao = regiao;
	}

	public double getPreco() {
		return preco;
	}

	public void setPreco(double preco) {
		if (preco >= 0) {
			this.preco = preco;
		} else {
			System.out.println("Preco invalido!");
		}
	}

	public double getTeorAlcoolico() {
		return teorAlcoolico;
	}

	public void setTeorAlcoolico(double teorAlcoolico) {
		this.teorAlcoolico = teorAlcoolico;
	}

	public int getQtdEstoque() {
		return qtdEstoque;
	}

	public void setQtdEstoque(int qtdEstoque) {
		if (qtdEstoque >= 0) {
			this.qtdEstoque = qtdEstoque;
		} else {
			System.out.println("Quantidade invalida!");
		}
	}

	public abstract void exibir();
	public abstract void servir();
	public abstract String classificarConsumo();
}
