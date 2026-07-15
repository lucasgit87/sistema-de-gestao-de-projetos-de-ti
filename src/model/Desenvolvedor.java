package model;

public class Desenvolvedor extends Colaborador implements Avaliavel {

	
	private String linguagemPrincipal;
	
	

	public Desenvolvedor(int id, String nome, double salarioBase, String linguagemPrincipal) {
		super(id, nome, salarioBase);
		this.linguagemPrincipal = linguagemPrincipal;
	}

	@Override
	public void avaliarDesempenho(double nota) {
		if(nota>= 7) {
			System.out.println("Desenpenho excelente");
		}else {
			System.out.println("Precisa melhorar");
		}
	}

	@Override
	public double calcularSalarioLiquido() {
		
		return 1.15*getSalarioBase();
	}

	public String getLinguagemPrincipal() {
		return linguagemPrincipal;
	}

	public void setLinguagemPrincipal(String linguagemPrincipal) {
		this.linguagemPrincipal = linguagemPrincipal;
	}

	
}
