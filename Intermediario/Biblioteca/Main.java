package Biblioteca;

import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		BibliotecaMetodos biblioteca = new BibliotecaMetodos();
		
		int opcao;
		
		do {
			System.out.println("\n=== MENU BIBLIOTECA ===");
			
            System.out.println("1. Cadastrar Livro");
            
            System.out.println("2. Cadastrar Usuário");
            
            System.out.println("3. Listar Livros");
            
            System.out.println("4. Listar Usuários");
            
            System.out.println("5. Emprestar Livro");
            
            System.out.println("6. Devolver Livro");
            
            System.out.println("7. Listar Empréstimos");
            
            System.out.println("0. Sair");
            
            System.out.print("Escolha uma opção: ");
            
            opcao = scan.nextInt();
            scan.nextLine(); 
            
            switch (opcao) {
			case 1: {
				System.out.println("Titulo");
				String titulo = scan.nextLine();
				
				System.out.println("Autor");
				String autor = scan.nextLine();
				
				System.out.println("ISBN");
				String isbn = scan.nextLine();
				biblioteca.cadastrarLivros(new Livro(titulo, autor, isbn));
				break;
			
			}
			case 2: {
				System.out.println("Nome");
				String nome = scan.nextLine();
				
				System.out.println("ID do usuario: ");
				String id = scan.nextLine();
				biblioteca.cadastrarUsuario(new Usuario(nome, id));
				break;
			}
			case 3: {
				biblioteca.listarLivros();
				break;
				
			}
			case 4: {
				biblioteca.listarUsuarios();
				break;
			}
			case 5: {
				System.out.println("ISBN do livro:");
				String isbnEmp = scan.nextLine();
				System.out.println("ID do usuario: ");
				String idUsuario = scan.nextLine();
				biblioteca.emprestarLivros(isbnEmp, idUsuario);
				break;
			}
			case 6: {
				System.out.println("ISBN do livro para devolver: ");
				String isbnDev = scan.nextLine();
				biblioteca.devolverLivros(isbnDev);
                break;				
			}
			case 7: {
				biblioteca.listarEmprestimos();
				break;
			}
			case 0: {
				System.out.println("Saindo");
				break;
				
			}
			default : {
				System.out.println("Opção invalida");
			}
			
		
			}
            
            
		}while (opcao != 0);
		
		scan.close();
		}
	

}
