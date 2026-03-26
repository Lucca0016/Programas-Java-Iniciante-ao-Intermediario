package javaMaratona;



public class EstruRepeticoes {
	public static void main(String[] args) {
		//while, do while , for
	int num = 10;

	while(num <= 20) {
		System.out.println(num);
		num += 1;
		
	}
	do {
		System.out.println("IMPRIMI PELO MENOS UMA VEZ");
}while (num <=20);

			for(int i=0;i < 10;i++) {
				System.out.println(i);
			}
		
			
//--------------------------------------------------------
			//exercicio
			//Imprima todos os numeros pares de 0 ate 1000000
			for(int e=9;e<=100; e++){
				if(e%2 == 0) {
					System.out.println(e);
//----------------------------------------------------------
					
					
					
					
					
	//Break 
	//Imprima os primeiros 25 numeros de um dado valor.Ex: 50
 int valorMax = 50;
 for(int i=0;i < valorMax; i++) {
	 if(i >25) {
		break;
	 }  System.out.println(i);
//-------------------------------------------------------------
	            //exercicio2 break
	 //dado o valor de um carro, descubra em quantas ele pode ser parcelado
	 //Condicao valorParcela >= 1000
	 double ValorTotal = 30000;
	 for (int parcela = 1; parcela <= ValorTotal; parcela ++) {
		 double valorParcela = ValorTotal / parcela;
	if(valorParcela >= 1000) {
	System.out.println("parcela "+ parcela + "R$" + valorParcela);
		
	}else {
		break;
		
	}
	 
 }
				}
				}
				
				 
			}
			
	}

}
