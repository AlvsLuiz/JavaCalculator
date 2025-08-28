package view;

import java.util.Scanner;

import model.Calc;
public class main {
	static Scanner scanner = new Scanner(System.in);
	static Calc c = new Calc();
	public static String menu() {
		System.out.println("Qual operação desejada?");
		System.out.println("1 - Soma");
		System.out.println("2 - Subtração");
		System.out.println("3 - Multiplicação");
		System.out.println("4 - Divisão");
		System.out.println("5 - Resto da Divisão");
		System.out.println("6 - Fatorial");
		System.out.println("7 - Decimal para Binario");
		System.out.println("8 - Decimal pra Hexadecimal");
		System.out.println("9 - Percentual");
		System.out.println("N - Sair");
		return scanner.next().toUpperCase();
		
	}
	public static void main(String[] args) {
		String choice;
		choice = menu();
		
		do {
			switch(choice) {
				case "1":
					System.out.println("Digite dois numeros para a operação");
					System.out.println(c.sum(scanner.nextDouble(), scanner.nextDouble()));
					break;
				case "2":
					System.out.println("Digite dois numeros para a operação");
					System.out.println(c.sub(scanner.nextDouble(), scanner.nextDouble()));
					break;
				case "3":
					System.out.println("Digite dois numeros para a operação");
					System.out.println(c.mult(scanner.nextDouble(), scanner.nextDouble()));
					break;
				case "4":
	
					System.out.println("Digite dois numeros para a operação");
					System.out.println(c.div(scanner.nextDouble(), scanner.nextDouble()));
					break;
				case "5":
	
					System.out.println("Digite dois numeros para a operação");
					System.out.println(c.res(scanner.nextDouble(), scanner.nextDouble()));
					break;
				case "6":
					System.out.println("Digite um numero para a operação");
					System.out.println(c.fac(scanner.nextInt()));
					break;
				case "7":
					System.out.println("Digite um numero para a operação");
					System.out.println(c.bin(scanner.nextInt()));
					break;
				case "8":
					System.out.println("Digite um numero para a operação");
					System.out.println(c.hex(scanner.nextInt()));
					break;
				case "9":
					System.out.println("Qual operacao deseja?");
					System.out.println("1 - Soma de percentual");
					System.out.println("2 - Subtração de percentual");
					System.out.println("3 - Percentual de um numero");
					choice = scanner.next();
					if(choice == "1") 
						c.sumPercentual(scanner.nextDouble(), scanner.nextDouble());
					else if (choice == "2")
						c.subPercentual(scanner.nextDouble(), scanner.nextDouble());
					else if (choice == "3")
						c.percentual(scanner.nextDouble(), scanner.nextDouble());
					else
						System.out.println("Escolha invalida");
					break;
				case "N":
					System.out.println("Saindo . . .");
				default:
					System.out.println("Escolha invalida");
			}
			System.out.println("Pressione Enter para continuar:");
			scanner.nextLine();
			choice = menu();
		}while(!choice.equals("N"));

	}

}
