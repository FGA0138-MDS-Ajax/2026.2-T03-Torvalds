package com.cancha.discipline.model;

import com.cancha.auth.model.Usuario;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.time.LocalDate;

/** Material de apoio publicado para uma disciplina. */
@Entity
@Table(name = "conteudo")
public class Conteudo {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "disciplina_id", nullable = false)
  private Disciplina disciplina;

  @Column(nullable = false, length = 120)
  private String titulo;

  @Column(nullable = false, length = 50)
  private String tipo;

  @Column(name = "url_ou_arquivo", nullable = false, length = 2048)
  private String urlOuArquivo;

  @Column(name = "data_publicacao", nullable = false)
  private LocalDate dataPublicacao;

  protected Conteudo() {}

  public Conteudo(
      Disciplina disciplina,
      String titulo,
      String tipo,
      String urlOuArquivo,
      LocalDate dataPublicacao) {
    this.disciplina = disciplina;
    this.titulo = titulo;
    this.tipo = tipo;
    this.urlOuArquivo = urlOuArquivo;
    this.dataPublicacao = dataPublicacao;
  }

  public Long getId() {
    return id;
  }

  public Disciplina getDisciplina() {
    return disciplina;
  }

  public String getTitulo() {
    return titulo;
  }

  public void setTitulo(String titulo) {
    this.titulo = titulo;
  }

  public void setTipo(String tipo) {
    this.tipo = tipo;
  }

  public void setUrlOuArquivo(String urlOuArquivo) {
    this.urlOuArquivo = urlOuArquivo;
  }

  public String getTipo() {
    return tipo;
  }

  public String getUrlOuArquivo() {
    return urlOuArquivo;
  }

  public LocalDate getDataPublicacao() {
    return dataPublicacao;
  }

  /** Quem publicou; vazio na carga de exemplo (V12, US11). */
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "autor_id")
  private Usuario autor;

  public Usuario getAutor() {
    return autor;
  }

  public void setAutor(Usuario autor) {
    this.autor = autor;
  }
}
