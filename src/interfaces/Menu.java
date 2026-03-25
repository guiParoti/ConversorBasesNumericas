package interfaces;

import java.util.Scanner;

import classes.ConversorBases;

public class Menu {
	private Scanner entrada;

	public Menu(Scanner entrada) {
		this.entrada = entrada;
		iniciar();
	}

	public void iniciar() {

		System.out.println("---------------- CONVERSOR DE BASES ----------------");
		while (true) {
			System.out.print("Selecione a base:\n" + "1- Decimal para binária\n" + "2- Binária para decimal\n"
					+ "3- Decimal para octal\n" + "4- Octal para decimal\n" + "5- Decimal para hexadecimal\n"
					+ "6- Hexadecimal para decimal\n" + "0- Sair\n" + "R: ");
			String opcaoStr = entrada.nextLine();

			try {
				int opcao = Integer.parseInt(opcaoStr);

				switch (opcao) {

				default:
					System.out.println("Insira uma opção de 0 a 6!");
					continue;
				case 1:
					decimalParaBinario();
					break;
				case 2:
					binarioParaDecimal();
					break;
				case 3:
					decimalParaOctal();
					break;
				case 4:
					octalParaDecimal();
					break;
				case 5:
					decimalParaHexadecimal();
					break;
				case 6:
					hexadecimalParaDecimal();
					break;
				case 0:
					System.out.println("Adeus...");
					return;
				}
			} catch (NumberFormatException e) {
				valorInvalido();
				continue;
			}
		}
	}

	public void decimalParaBinario() {
		System.out.println("Insira um número na base decimal: ");
		String entradaDecimal = entrada.nextLine();
		try {
			int entradaInt = Integer.parseInt(entradaDecimal);
			String resultado = ConversorBases.decimalParaBinario(entradaInt);
			System.out.println(entradaInt + " na base binária: " + resultado);
			linhas();
		} catch (NumberFormatException e) {
			valorInvalido();
		}

	}

	public void binarioParaDecimal() {
		System.out.println("Insira um número na base binária: ");
		String entradaBinaria = entrada.nextLine();
		try {
			int valorDecimal = ConversorBases.binarioParaDecimal(entradaBinaria);
			System.out.println(entradaBinaria + " na base decimal: " + valorDecimal);
			linhas();
		} catch (Exception e) {
			valorInvalido();
		}
	}

	public void decimalParaOctal() {
		System.out.println("Insira um número na base decimal: ");
		String entradaDecimal = entrada.nextLine();
		try {
			int valorDecimal = Integer.parseInt(entradaDecimal);
			String resultado = ConversorBases.decimalParaOctal(valorDecimal);
			System.out.println(valorDecimal + " na base octal: " + resultado);
			linhas();
		} catch (NumberFormatException e) {
			valorInvalido();
		}
	}

	public void octalParaDecimal() {
		System.out.println("Insira um número na base octal: ");
		String entradaOctal = entrada.nextLine();
		try {
			int valorDecimal = ConversorBases.octalParaDecimal(entradaOctal);
			System.out.println(entradaOctal + " na base decimal: " + valorDecimal);
			linhas();
		} catch (Exception e) {
			valorInvalido();
		}
	}

	public void decimalParaHexadecimal() {
		System.out.println("Insira um número na base decimal: ");
		String entradaDecimal = entrada.nextLine();
		try {
			int valorDecimal = Integer.parseInt(entradaDecimal);
			String resultado = ConversorBases.decimalParaHexadecimal(valorDecimal);
			System.out.println(valorDecimal + " na base hexadecimal: " + resultado);
			linhas();
		} catch (NumberFormatException e) {
			valorInvalido();
		}
	}

	public void hexadecimalParaDecimal() {
		System.out.println("Insira um valor na base hexadecimal: ");
		String entradaHexadecimal = entrada.nextLine();
		try {
			int valorDecimal = ConversorBases.hexadecimalParaDecimal(entradaHexadecimal);
			System.out.println(entradaHexadecimal + " na base decimal: " + valorDecimal);
			linhas();
		} catch (Exception e) {
			valorInvalido();
		}
	}

	public void valorInvalido() {
		System.out.println("---------------------------------------------");
		System.out.println("Valor inválido!");
		System.out.println("---------------------------------------------");
	}

	public void linhas() {
		System.out.println("---------------------------------------------");
	}
}
