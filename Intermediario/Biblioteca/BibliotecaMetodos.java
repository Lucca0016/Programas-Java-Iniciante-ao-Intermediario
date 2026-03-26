package Biblioteca;

import java.util.ArrayList;

public class BibliotecaMetodos {
  private ArrayList<Livro> livros =  new ArrayList<>();
  private ArrayList<Usuario> usuarios = new ArrayList<>();
  private ArrayList<Emprestimo> emprestimo = new ArrayList<>();
  
  public void cadastrarLivros(Livro livro) {
	  livros.add(livro);
	  System.out.println("Livro cadastrado com sucesso");
	  
  }
  public void cadastrarUsuario(Usuario usuario) {
	  usuarios.add(usuario);
	  System.out.println("Usuario cadastrado com sucesso");
	  
  }
  public void listarLivros() {
	   if(livros.isEmpty()) {
		   System.out.println("Nenhum livro cadastrado");
		   return;
	   }
	   
	   System.out.println("Livros");
	   
	   for(Livro livro : livros) {
		   System.out.println(livro);
	   }
  }
  
  public void listarUsuarios() {
	  if(usuarios.isEmpty()) {
		  System.out.println("Nenhum usuario cadastrado");
	  }
	  System.out.println("Usuarios");
	  
	  for(Usuario usuario : usuarios) 
	  {
		  System.out.println(usuario);
	  }
	  
  }
  public void emprestarLivros(String isbn , String idUsuario) {
	  Livro livro = encontrarLivrosPorIsbn(isbn);
	  Usuario usuario = encontrarLivroPorId(idUsuario);
	  
	  if(livro == null) {
		  System.out.println("LIvro não encontrado");
		  
	  }
	  else if(usuario == null) {
		  System.out.println("Usuario não encontrado");
	
	  }
	  else if(livro.isEmprestado()) {
		  System.out.println("Livro ja emprestado");
	  }
	  else {
		  livro.setEmprestado(true);
		  emprestimo.add(new Emprestimo(livro, usuario));
		  System.out.println("Livro emprestado com sucesso");
	  }
  }
  
 
public void devolverLivros(String isbn) {
	Livro livro = encontrarLivrosPorIsbn(isbn);
	  
	  if(livro != null && livro.isEmprestado()) {
		  livro.setEmprestado(false);
		  System.out.println("Livro devolvido com sucesso");
	  }
	  else {
		  System.out.println("Livro não esta emprestado ");
	  }
	  
  }
  public void listarEmprestimos() {
	  if(emprestimo.isEmpty()) {
		  System.out.println("Nenhum emprestimo encontrado");
		  return;
	  }
	  System.out.println("Emprestimos");
	  for(Emprestimo e : emprestimo) {
		  System.out.println(e);
	  }
  }
  public Livro encontrarLivrosPorIsbn(String isbn) {
	  for(Livro i : livros) {
		  if(i.getIsbn().equalsIgnoreCase(isbn)) {
			  return i;
		  }
	  }
	  return null;
  }
  public Usuario encontrarLivroPorId(String id) {
	  for(Usuario u : usuarios) {
		  if(u.getId().equalsIgnoreCase(id)) {
			  return u;
		  }
		  
	  }return null;	
  }
}
