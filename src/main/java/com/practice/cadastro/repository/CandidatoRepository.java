package com.practice.cadastro.repository;

import java.util.List;

import org.springframework.data.repository.CrudRepository;

import com.practice.cadastro.models.Candidato;
import com.practice.cadastro.models.Vaga;

public interface CandidatoRepository extends CrudRepository<Candidato, Long> {

  Candidato findById(long id);

  Candidato findByRg(String rg);

  Iterable findByVaga(Vaga vaga);

  List<Candidato> findByName(String name);
}
