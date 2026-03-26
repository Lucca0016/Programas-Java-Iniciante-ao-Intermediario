package Carrinho;
import java.util.List;
import java.util.Scanner;

public class Loja {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int opcao;
		
		Carrinho carrinho = new Carrinho();
		
		 List<Produto> catalogo = List.of(
		            new Produto(1, "Notebook", 3500.00),
		            new Produto(2, "Celular", 6000.00),
		        new Produto(3, "Fone", 200.00),
		        new Produto(4, "Televisão", 4000.00)
		        );
				catalogo.forEach(System.out::println);
		
		
		while(true)
		{
			System.out.println("Loja Virtual");
			
			System.out.println("1 - Ver Produtos");
			
			System.out.println("2 - Adicionar ao carrinho");
			
			System.out.println("3 - Remover do carrinho");
			
			System.out.println("4 - Ver carrinho");
			
			System.out.println("5 - Aplicar cupom");
			
			System.out.println("6 - Finalizar compra");
			
			System.out.println("0 - Sair");
			
			System.out.println("Escolha: ");
			opcao = scan.nextInt();
			
		
		
		switch (opcao) {
		case 1: {
			
		catalogo.forEach(System.out::println);
		break;
		}
		case 2: {
			System.out.println("Digite o ID do produto");
			int id = scan.nextInt();
			
			System.out.println("Quantidade: ");
			int qtd = scan.nextInt();
			
			catalogo.stream()
			    .filter(p -> p.getId() == id)
			    .findFirst()
			    .ifPresent(p -> carrinho.adicionarProduto(p, qtd));
			break;
			    
	
		}
		case 3: {
			System.out.println("ID do produto que quer remover: ");
			carrinho.removerProduto(scan.nextInt());
			break;
		}
			
		case 4: {
			carrinho.listarItens();
			
		}
		case 5: {
			System.out.println("Digite o codigo do cupom: ");
			String cupom = scan.nextLine();
			
			double desconto = CupomCarrinho.validarCuporm(cupom);
			
			if(desconto > 0 ) 
			{
				carrinho.aplicarDesconto(desconto);
				System.out.println("Desconto aplicado com sucesso");
			}
			else 
			{
				System.out.println("Cupom invalido");
			}
			break;
		}
			
			
		
		case 6: {
			carrinho.listarItens();
			System.out.println("Compra Finalizada. Obrigado!!");
			return;
		}
			
		
		case 0: {
			
				}
		
			}
		}
	}
}