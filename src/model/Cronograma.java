package model;

public class Cronograma {

	private String dataInicio;
	private int duracaoSemanas;
	
	public Cronograma(String dataInicio, int duracaoSemanas) {
		this.dataInicio = dataInicio;
		this.duracaoSemanas = duracaoSemanas;
	}

	public String getDataInicio() {
		return dataInicio;
	}

	public void setDataInicio(String dataInicio) {
		this.dataInicio = dataInicio;
	}

	public int getDuracaoSemanas() {
		return duracaoSemanas;
	}

	public void setDuracaoSemanas(int duracaoSemanas) {
		this.duracaoSemanas = duracaoSemanas;
	}
	
	
	
}
