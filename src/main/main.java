package main;

import model.*;

public class main {

	public static void main(String[] args) {
	
		Colaborador dev1 = new Desenvolvedor(1, "Alice Silva",5000,"Java");
		Colaborador dev2 = new Desenvolvedor(2, "Bruno Costa",4500,"Python");
		Colaborador gerente = new Gerente(3,"Carlos Souza",8000,2500);
		Projeto projeto = new Projeto("Sistema E-Commerce","10/07/2026",12);
		projeto.adicionarTarefa("Modelagem do Banco de Dados", 40);
		projeto.adicionarTarefa("Desenvolvimento da API Rest", 80);
		projeto.adicionarTarefa("Testes de Integração", 30);
		projeto.alocarColaborador(dev1);
		projeto.alocarColaborador(dev2);
		projeto.alocarColaborador(gerente);
		System.out.println("Teste de Avaliação de Desempenho(Interface)");
		if(dev1 instanceof Avaliavel) {
			((Avaliavel)dev1).avaliarDesempenho(8.5);
		}
		if(dev2 instanceof Avaliavel) {
			((Avaliavel)dev2).avaliarDesempenho(6.0);
		}
		System.out.println("Folha de Pagamento da Equipe do Projeto(Polimorfismo)");
		projeto.exibirFolhaPagamento();
		System.out.println("Relatório Completo do Projeto");
		projeto.exibirRelatorioProjeto();
	}

}