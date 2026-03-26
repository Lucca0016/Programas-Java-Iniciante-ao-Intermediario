package javaMaratona;

public class Switch {public static void main(String[] args) {
	  //char , int, byte, short, enum, String
	String idade = "8";
	switch (idade) {
	case "1":
		System.out.println("8");
		
		break;
	case "2":
		System.out.println("9");
		
		break;
	case "3":
		System.out.println("10");
		
		break;
	case "4":
		System.out.println("11");
		
		break;
	case "5":
		System.out.println("12");
		
		break;
	case "6":
		System.out.println("13");
		
		break;
		

	default:
		System.out.println("Invalido");
		break;
	}
	//Utilizando switch e dados os valores de 1 a 7, imprima se é dia util ou fds
	//Considerando domingo com dia 1
	byte dia = 8;
	switch (dia) {
	case 1:
		
	case 7:
		
	System.out.println("Final de semana");
	break;
	
	case 2:
		
	case 3:
		
	case 4:
		
	case 5:
		
	case 6:
		
	System.out.println("Dia util");
	break;
	
	default:
		System.out.println("Dia invalido");
	}
	int salario = 7000;
	
	switch(salario ) {
	case 5000:
		System.out.println("Menor salario ");
		break;
	case 6000:
		System.out.println("3 maior salario ");
		break;
	case 7000:
		System.out.println("2 maior salario ");
		break;
	case 8000:
		System.out.println("Maior salario ");
		break;
		default:
			System.out.println("Salario nao registrado");
		
	
	}
	
	

}
}
