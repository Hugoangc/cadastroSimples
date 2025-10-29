package com.practice.cadastro.models;

import java.io.Serializable;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.validation.constraints.NotEmpty;

@Entity
public class Vaga implements Serializable {

  @Id
  @GeneratedValue(strategy = GenerationType.AUTO)
  private long code;

  @NotEmpty
  private String nome;
  @NotEmpty
  private String descricao;
  @NotEmpty
  private String data;
  @NotEmpty
  private String salario;

  @OneToMany(mappedBy = "vaga", cascade = CascadeType.REMOVE)
  private List<Candidato> candidatos;

  public long getCode() {
    return code;
  }

  public void setCode(long code) {
    this.code = code;
  }

  public String getNome() {
    return nome;
  }

  public void setNome(String nome) {
    this.nome = nome;
  }

  public String getDescricao() {
    return descricao;
  }

  public void setDescricao(String descricao) {
    this.descricao = descricao;
  }

  public String getData() {
    return data;
  }

  public void setData(String data) {
    this.data = data;
  }

  public String getSalario() {
    return salario;
  }

  public void setSalario(String salario) {
    this.salario = salario;
  }

  public List<Candidato> getCandidatos() {
    return candidatos;
  }

  public void setCandidatos(List<Candidato> candidatos) {
    this.candidatos = candidatos;
  }

}
