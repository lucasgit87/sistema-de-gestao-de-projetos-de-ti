package model;

public abstract class Colaborador {
	private int id;
	private String nome;
	private double salarioBase;

	public Colaborador(int id, String nome, double salarioBase) {
		super();
		this.id = id;
		this.nome = nome;
		this.salarioBase = salarioBase;
	}

	public abstract double calcularSalarioLiquido();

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

	public double getSalarioBase() {
		return salarioBase;
	}

	public void setSalarioBase(double salarioBase) {
		this.salarioBase = salarioBase;
	}

}
