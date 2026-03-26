package javaMaratona;

public class Continue {
public static void main(String[] args) {
	double ValorTotal = 30000;
	 for (int parcela =(int) ValorTotal; parcela >= 1; parcela --) {
		 double valorParcela = ValorTotal / parcela;
	if(valorParcela < 1000) {
		continue;
	
}System.out.println("parcela "+ parcela + " R$ " + valorParcela);
}
}
}
