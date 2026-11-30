package com.cancha.discipline.model;

import com.cancha.auth.model.Usuario;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import java.util.LinkedHashSet;
import java.util.Set;

/**
 * Matéria (turma) criada pelo Administrador. Os Representantes escolhidos por ele publicam os
 * conteúdos e matriculam os alunos.
 */
@Entity
@Table(name = "disciplina")
public class Disciplina {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false, length = 120)
  private String nome;

  @Column(name = "periodo_letivo", nullable = false, length = 10)
  private String periodoLetivo;

  @ManyToMany
  @JoinTable(
      name = "disciplina_representante",
      joinColumns = @JoinColumn(name = "disciplina_id"),
      inverseJoinColumns = @JoinColumn(name = "representante_id"))
  private Set<Usuario> representantes = new LinkedHashSet<>();

  protected Disciplina() {}

  public Disciplina(String nome, String periodoLetivo) {
    this.nome = nome;
    this.periodoLetivo = periodoLetivo;
  }

  public Long getId() {
    return id;
  }

  public String getNome() {
    return nome;
  }

  public void setNome(String nome) {
    this.nome = nome;
  }

  public String getPeriodoLetivo() {
    return periodoLetivo;
  }

  public void setPeriodoLetivo(String periodoLetivo) {
    this.periodoLetivo = periodoLetivo;
  }

  public Set<Usuario> getRepresentantes() {
    return representantes;
  }

  public boolean temRepresentante(Long usuarioId) {
    return representantes.stream().anyMatch(r -> r.getId().equals(usuarioId));
  }
}
