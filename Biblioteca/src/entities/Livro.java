package entities;

public class Livro {

	private String titulo;
	private int anoPublicacao;
	Autor autor;

	public Livro(String titulo, int anoPublicacao, Autor autor) {
		super();
		this.titulo = titulo;
		this.anoPublicacao = anoPublicacao;
		this.autor = autor;
	}

	
	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public int getAnoPublicacao() {
		return anoPublicacao;
	}

	public void setAnoPublicacao(int anoPublicacao) {
		this.anoPublicacao = anoPublicacao;
	}

	public Autor getAutor() {
		return autor;
	}

	public void setAutor(Autor autor) {
		this.autor = autor;
	}

	public void exibirDetalhes() {
		System.out.println("Título: " + titulo);
		System.out.println("Ano de publicação do livro: " + anoPublicacao);
		System.out.println("Autor: " + autor.getNome());
		System.out.println("Nome do autor: " + autor.getNome());
		System.out.println("Nacionalidade do autor: " + autor.getNacionalidade());
		System.out.println("=================");
	}

}
