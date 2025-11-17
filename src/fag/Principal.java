package fag;

import java.util.Scanner;
import fag.objetos.ContaBancaria;
import fag.objetos.Filme;
import fag.objetos.Funcionario;
import fag.objetos.Retangulo;
import fag.objetos.Musica;
import fag.objetos.Pessoa;
import fag.objetos.ContaLuz;
import fag.objetos.BicicletaAlugada;
import fag.objetos.ProdutoEstoque;
import fag.objetos.Temperatura;

public class Principal {

	public static void main(String[] args) {
	
	Scanner scan = new Scanner(System.in);
	ContaBancaria Conta = new ContaBancaria();
	Filme filme1 = new Filme("Extraordinário", 4.8);
	Funcionario func1 = new Funcionario();
	Retangulo ret = new Retangulo();
	Musica music = new Musica("Mavambo", 197);
	Musica music2 = new Musica("Memórias Póstumas do Herói", 108);
	Pessoa pessoa = new Pessoa();
	ContaLuz luz = new ContaLuz(150, 0.80);
	BicicletaAlugada bike = new BicicletaAlugada(2, 4.50);
	ProdutoEstoque prod = new ProdutoEstoque("Borracha", 5);
	Temperatura temp = new Temperatura(28);
	
	System.out.println("Objetos: 1-ContaBancaria, 2-Filme, 3-Funcionario, 4-Retangulo, 5-Musica, 6-IMC, 7-ContaLuz, 8-Bike, 9-ProdutoEstoque, 10-Temperatura.");
	int obj = scan.nextInt();
	scan.nextLine();
	
	switch (obj) {
	case 1:
		System.out.println("Digite seu nome:");
		Conta.setTitular(scan.nextLine());
		
		System.out.println("titular da conta:" +Conta.getTitular());
		
		System.out.println("1- saldo; 2- depositar; 3- sacar; 4- sair");
		int opc = scan.nextInt();
		scan.nextLine();
		
		while (opc != 4) {
			switch (opc) {
			case 1:
				System.out.println(Conta.getSaldo());
				break;
			
			case 2:
				System.out.println("Digite a quantia para depositar");
				Conta.depositar(scan.nextDouble());
				break;
			case 3:
				System.out.println("Digite a quantia para sacar");
				Conta.sacar(scan.nextDouble());
				break;
			}
			
			System.out.println("1- saldo; 2- depositar; 3- sacar; 4- sair");
			opc = scan.nextInt();
		}
		
		break;
	case 2:
		System.out.println(filme1.exibir());
		System.out.println("Cadastre um filme também, Digite o Titulo: (Um Sonho Possível)");
		Filme filme2 = new Filme();
		filme2.setTitulo(scan.nextLine());
		System.out.println("Agora a Avaliacao: (ex 4,9)");
		filme2.setAvaliacao(scan.nextDouble());
		scan.nextLine();
		System.out.println(filme2.exibir());
		System.out.println(filme1.exibir());
		break;
	case 3:
		double percentual;
		System.out.println("Digite o nome do Funcionario:");
		func1.setNome(scan.nextLine());
		System.out.println("Digite o Salario do Funcionario:");
		func1.setSalario(scan.nextDouble());
		scan.nextLine();
		System.out.println("Digite o percentual: (ex: 10)");
		func1.aumentarSalario(percentual = scan.nextDouble());
		scan.nextLine();
		System.out.println("Nome: "+func1.getNome()+" Salário: "+func1.getSalario()+" Com Aumento: "+func1.aumentarSalario(percentual));
		break;
	case 4:
		System.out.println("Digite a Largura:");
		ret.setLargura(scan.nextDouble());
		scan.nextLine();
		System.out.println("Digite a Altura:");
		ret.setAltura(scan.nextDouble());
		scan.nextLine();
		System.out.println("Area do Retangulo: "+ret.area());
		System.out.println("Perimetro do Retangulo: "+ret.perimetro());
		break;
	case 5:
		System.out.println("Titulo: "+music.getTitulo()+". "+music.FormatarDuracao());
		System.out.println("Titulo: "+music2.getTitulo()+". "+music2.FormatarDuracao());
		break;
	case 6:
		System.out.println("Digite seu nome: ");
		pessoa.setNome(scan.nextLine());
		System.out.println("Digite seu peso: ");
		pessoa.setPeso(scan.nextDouble());
		scan.nextLine();
		System.out.println("Digite sua altura: ");
		pessoa.setAltura(scan.nextDouble());
		scan.nextLine();
		
		double imc = pessoa.calcularIMC(pessoa.getPeso(), pessoa.getAltura());
		pessoa.classificacaoIMC(imc);
		
		System.out.println(pessoa.classificacaoIMC(imc));
		break;
	case 7:
		System.out.println("Com um consumo de 150 Kwh, sendo o valor 0,80 por Kwh consumido: "+luz.calcularValorTotal());
		break;
	case 8:
		System.out.println("Com duas horas de bike, cada hora sendo 4.50, o valor total é: "+bike.CalcularValor());
		break;
	case 9:
		System.out.println("Nós temos: "+prod.getNome()+" Com um estoque de: "+prod.getQuantidade());
		System.out.println("Deseja alterar a quantidade em estoque? 1-Adicionar, 2-Remover, 0-Sair");
		int qtd = scan.nextInt();
		scan.nextLine();
		int number=0;
		switch (qtd) {
			case 0:
				break;
			case 1: 
				System.out.println("Digite o quanto você deseja adicionar: ");
				number = scan.nextInt();
				scan.nextLine();
				prod.adicionarEstoque(number);
				System.out.println("O Estoque agora é: "+prod.getQuantidade());
				break;
			case 2:
				System.out.println("Digite o quanto você deseja remover: ");
				number = scan.nextInt();
				scan.nextLine();
				prod.removerEstoque(number);
				System.out.println("O estoque agora é: "+prod.getQuantidade());
				break;
			}
		break;
	case 10:
		System.out.println("A temperatura é: "+temp.getCelsius()+" Celsius, em Fahrenheit é: "+temp.paraFah(temp.getCelsius())+", em Kelvin é: "+temp.paraKel());
		break;
	}
	
	
	
	scan.close();
	
	}
	
	
}

	






