import java.util.Scanner;
public class Pessoas {
	public static void main(String[] args) {
	Scanner scan = new Scanner(System.in);
	int  sexo,mulheres= 0, homens = 0;
	
	float altura,soma = 0,mediaHomens=0,mediaMulheres=0,maior=0,menor=0;
			


	for (int i=0; i<10; ++i);
			System.out.println("Escolha seu sexo (1 Mulher, 2 homem): ");
			sexo = scan.nextInt();
			System.out.println("Digite sua altura");
			altura = scan.nextFloat();
			if (sexo == 1) {
                mulheres++;
            } else if (sexo == 2) {
                homens++;
                soma = soma + altura;
            } else {
                System.out.println("Opção sexo inválido!");
            }
            if (altura > maior) {
                 maior = altura;
            } else if (altura < menor){
                menor = altura;
            }
        
        mediaHomens = soma / homens;
        


        System.out.println("A maior altura do grupo é de " + maior + " m, e a menor é de " + menor + " m");
        System.out.println("A média de altura dos homens é " + mediaHomens + " m");
        System.out.println("O número de mulheres é " + mulheres);

        scan.close();
	}
			
	
}


