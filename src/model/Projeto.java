package model;

import java.util.ArrayList;
import java.util.List;

public class Projeto {
	private String nome;
	private Cronograma cronograma;
	private List<Tarefa> tarefas;
	private List<Colaborador> equipe;
	public Projeto(String nome,String dataInicio, int duracaoSemanas) {
		this.nome = nome;
		this.cronograma = new Cronograma(dataInicio, duracaoSemanas);
		this.tarefas = new ArrayList<>();
		this.equipe = new ArrayList<>();
	}
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public void adicionarTarefa(String descricao, int esforcoHoras) {
		Tarefa tarefa = new Tarefa(descricao,esforcoHoras );
		tarefas.add(tarefa);
	}
	public void alocarColaborador(Colaborador c) {
		equipe.add(c);
	}
	public void exibirFolhaPagamento() {
		for (Colaborador c : equipe) {
			System.out.println("Nome do colaborador: "+c.getNome());
			System.out.println("Salário Líquido: R$"+c.calcularSalarioLiquido());
		}
	}
	public void exibirRelatorioProjeto() {
		System.out.println("Nome do projeto: "+nome);
		System.out.println("Cronograma");
		System.out.println("Data de Início: "+cronograma.getDataInicio());
		System.out.println("Duração em semanas: "+cronograma.getDuracaoSemanas());
		System.out.println("Tarefas");
		for (Tarefa t : tarefas) {
			System.out.println("Descrição da tarefa: "+t.getDescricao());
			System.out.println("Esforço em horas: "+t.getEsforcoHoras());
		}
		System.out.println("Equipe");
		for (Colaborador c : equipe) {
			System.out.println("Identificador: "+c.getId());
			System.out.println("Nome do Colaborador: "+c.getNome());
			System.out.println("Salário Base: R$"+c.calcularSalarioLiquido());
		}
	}
}