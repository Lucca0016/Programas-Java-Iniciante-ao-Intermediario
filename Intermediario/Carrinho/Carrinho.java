package Carrinho;

import java.util.ArrayList;
import java.util.List;

public class Carrinho {
   private List<Carrinho> itens = new ArrayList<>();
   
   private double desconto = 0.0;
   
   public void adicionarProduto(Produto produto, int quantidade) {
	   itens.add(new ItemCarrinho(produto,quantidade));
   }
   public void removerProduto(int idProduto) {
	   itens.removeIf(item -> item.getProduto().getId() == idProduto);
   }
   
   private Produto getProduto() {

	return null;
}
public void aplicarDesconto(double desconto) {
	 
	this.desconto = desconto;
	   
   }
   public double getTotal() {
	   double total = 0;
	   for(Carrinho item : itens) {
		   total += item.getTotal();
		   
	   }
	   return total * (1- desconto);
   }
   public void listarItens() {
	   for(ItemCarrinho item : itens) {
		   System.out.println(item);
	   }
	   System.out.println("Total com desconto : R$ %.2f%n" + getTotal());
   }
}
