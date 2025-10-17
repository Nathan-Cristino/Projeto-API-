package org.serratec.Biblioteca.domain;



import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity

public class Livro {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@NotBlank (message = "Preencha o Titulo") 
	@Size(max=40, message = "Tamanho máximo de 40 Caraceteres")
	private String titulo;
	
	@NotNull (message = "Preencha a Quantidade de Página")
	private Integer qtdPagina;

	@Embedded
	@Valid
	private Publicacao publicacao;
		
	public Livro() {
		
	}

	public Livro(
			 String titulo,
			Integer qtdPagina,
			Publicacao publicacao) {
		
		this.titulo = titulo;
		this.qtdPagina = qtdPagina;
		this.publicacao = publicacao;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public Integer getQtdPagina() {
		return qtdPagina;
	}

	public void setQtdPagina(Integer qtdPagina) {
		this.qtdPagina = qtdPagina;
	}

	public Publicacao getPublicacao() {
		return publicacao;
	}

	public void setPublicacao(Publicacao publicacao) {
		this.publicacao = publicacao;
	}
	
}
