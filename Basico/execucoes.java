package Projeto2;

import java.util.Scanner;

public class execucoes {

	public static void main(String[] args) {
		
		try {
	int numero = 0;
	Scanner scan = new Scanner(System.in);
	System.out.println("Escolha um numero: ");
	numero = Integer.parseInt(scan.nextLine());
	System.out.println("O numero escolhido foi: " + numero);
	
	}catch(Exception a) {
		System.out.println("O erro foi:" + a.getMessage());
		
	
	}

}
}
