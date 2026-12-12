package Entities;

public class Produto {

	private String nome;
	private double price;
	private int qtdade;
	private double total;
	
	public Produto(String nome, double price, int qtdade) {
		this.nome = nome;
		this.price = price;
		this.qtdade = qtdade;
	}
	
	public Produto(String nome, double total) {
		this.nome = nome;
		this.total = total;
	}
	
	public Produto () {
		
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public int getQtdade() {
		return qtdade;
	}

	public void setQtdade(int qtdade) {
		this.qtdade = qtdade;
	}
	
	public double getTotal() {
		return this.total;
	}
	
	public void setTotal(double total) {
		this.total = total;
	}
	
	
	
}
