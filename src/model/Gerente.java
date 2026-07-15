package model;

public class Gerente extends Colaborador {

	private double bonusFixo; 
	
	public Gerente(int id, String nome, double salarioBase, double bonusFixo) {
		super(id, nome, salarioBase);
		this.bonusFixo = bonusFixo;
	}




	@Override
	public double calcularSalarioLiquido() {
		
		return getSalarioBase()+bonusFixo;
	}

}
