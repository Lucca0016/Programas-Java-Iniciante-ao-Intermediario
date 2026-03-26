package Carrinho;

import java.util.HashMap;
import java.util.Map;

public class CupomCarrinho {
	private static Map<String, Double> cupons = new HashMap<>();
	
	static {
	cupons.put("DESC10", 0.10);
	cupons.put("DESC15", 0.15);
	
	}
	
	public static double validarCuporm(String codigo) {
		return cupons.getOrDefault(codigo.toUpperCase(), 0.0);
	}

}
