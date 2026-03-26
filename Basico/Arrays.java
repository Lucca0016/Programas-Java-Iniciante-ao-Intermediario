package javaMaratona;

public class Arrays {
	public static void main(String[] args) {
	int[] hora = new int[3];
	hora[0] = 115;
	hora[1] = 111;
	hora[2] = 112;
	//array multidimensional ATIVACAO
	for (int[] arrayBase : 	hora) {
		for (int num : arrayBase) {
		System.out.println(num);
		
	}
		System.out.println("-----------------------");
	}
	for (int j = 0; j < hora.length;j ++) {
	for (int i = 0; i < hora.length; i++) {
		System.out.println(hora[j]);
		
	}
}
	
}
		
		
	}
	



