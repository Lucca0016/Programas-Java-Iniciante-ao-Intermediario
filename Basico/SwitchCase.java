package Projeto;

import java.util.Scanner;

public class SwitchCase {
	public static void main(String[] args) {
	

	Scanner scan = new Scanner(System.in);
	
	String resultado ;
	System.out.println("Escolha um numero de 1 a 3" );
	 resultado = scan.nextLine();
	switch (resultado) {
	case "1" :
	System.out.println("Amoe");
	break;
	case "2": 
	System.out.println("Dinheiro");
	break;
	case "3":
		break;
	default:System.out.println("Nenhum dos dois");
	break;
		}
	
	

		
		
	}
	
		
	

}
