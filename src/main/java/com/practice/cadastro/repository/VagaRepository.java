package com.practice.cadastro.repository;

import java.util.List;

import org.springframework.data.repository.CrudRepository;

import com.practice.cadastro.models.Vaga;

public interface VagaRepository extends CrudRepository<Vaga, Long> {

  Vaga findById(long code);

  List<Vaga> findByNome(String nome);

}
