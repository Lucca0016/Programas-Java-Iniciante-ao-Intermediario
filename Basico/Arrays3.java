package javaMaratona;

public class Arrays3 {
	public static void main(String[] args) {
		int[] idade = new int[3];
    
		idade[0] = 2;
		idade[1] = 6;
		idade[2] = 8;
		for (int i = 0; i < idade.length; i++) {
		System.out.println(idade[i]);
			
		}
		int[]resultado = new int[4]; //numeros : {1, 2, 3}
		int[] numeros1 = {1,2,4,3,3,3};
		int[] numeros2 = {7,7,7,7,7};
		for (int i : numeros2) {
			System.out.println(i);
			
		}
	}

}
