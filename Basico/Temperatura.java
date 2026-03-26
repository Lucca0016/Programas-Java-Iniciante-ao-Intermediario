
public class Temperatura {
	public static void main(String[] args) {
		double C, K, RE, Ra, F;
		C = 2.43;
		F = C *1.8 + 32;
		System.out.println("A temperatura em Farhrenheit é: " + F);
		K = C + 273.15;
		System.out.println("A temperatura em Kelvin é: " + K);
		Ra = C * 1.8 + 32 + 459.67;
		System.out.println("A temperatura em Rankine é: " + Ra);
		RE = C * 0.8;
		System.out.println("A temperatura em Celsius é: " + RE);
		
	}

}
