package model;

public class Tarefa {

	private String descricao;
	private int esforcoHoras;
	public Tarefa(String descricao, int esforcoHoras) {
		this.descricao = descricao;
		this.esforcoHoras = esforcoHoras;
	}
	public String getDescricao() {
		return descricao;
	}
	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}
	public int getEsforcoHoras() {
		return esforcoHoras;
	}
	public void setEsforcoHoras(int esforcoHoras) {
		this.esforcoHoras = esforcoHoras;
	}
	
	
}
