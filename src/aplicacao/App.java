package aplicacao;

import java.util.Scanner;

import interfaces.Menu;

public class App {

	public static void main(String[] args) {
		
		Scanner entrada = new Scanner(System.in);
		new Menu(entrada);
	}
}
