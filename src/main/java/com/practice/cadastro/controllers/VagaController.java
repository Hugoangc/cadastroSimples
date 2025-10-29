package com.practice.cadastro.controllers;

import java.lang.ProcessBuilder.Redirect;

import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.practice.cadastro.models.Candidato;
import com.practice.cadastro.models.Vaga;
import com.practice.cadastro.repository.CandidatoRepository;
import com.practice.cadastro.repository.VagaRepository;

import jakarta.validation.Valid;

@Controller
public class VagaController {

  private VagaRepository vagaRepository;
  private CandidatoRepository candidatoRepository;

  @GetMapping(value = "/cadastrarVaga")
  public String form() {
    return "vaga/formVaga";
  }

  @PostMapping(value = "/cadastrarVaga")
  public String form(@Valid Vaga vaga, BindingResult result, RedirectAttributes attributes) {
    if (result.hasErrors()) {
      attributes.addFlashAttribute("mensagem", "Verifique os campos!");
      return "redirect:/cadastrarVaga";
    }
    vagaRepository.save(vaga);
    attributes.addFlashAttribute("mensagem", "Vaga cadastrada com sucesso!");
    return "redirect:/cadastrarVaga";
  }

  @RequestMapping(value = "/vagas")
  public ModelAndView listarVagas() {
    ModelAndView mv = new ModelAndView("vaga/listaVagas");
    Iterable<Vaga> vagas = vagaRepository.findAll();
    mv.addObject("vagas", vagas);
    return mv;
  }

  @GetMapping(value = "/vaga/{id}")
  public ModelAndView detalhesVaga(@PathVariable("id") long id) {
    Vaga vaga = vagaRepository.findById(id);
    ModelAndView mv = new ModelAndView("vaga/detalhesVaga");
    mv.addObject("vaga", vaga);
    Iterable candidatos = candidatoRepository.findByVaga(vaga);
    mv.addObject("candidatos", candidatos);
    return mv;
  }

  @DeleteMapping(value = "/vaga/{id}")
  public String deletarVaga(@PathVariable("id") long id, RedirectAttributes attributes) {
    Vaga vaga = vagaRepository.findById(id);
    vagaRepository.delete(vaga);
    attributes.addFlashAttribute("mensagem", "Vaga deletada com sucesso!");
    return "redirect:/vagas";
  }

  @PostMapping(value = "/vaga/{id}")
  public String detalhesVaga(@PathVariable("id") long id, @Valid Candidato candidato, BindingResult result,
      RedirectAttributes attributes) {
    if (result.hasErrors()) {
      attributes.addFlashAttribute("mensagem", "Verifique os campos!");
      return "redirect:/vaga/" + id;
    }
    if (candidatoRepository.findByRg(candidato.getRg()) != null) {
      attributes.addFlashAttribute("mensagem", "CPF já cadastrado!");
      return "redirect:/vaga/" + id;
    }
    Vaga vaga = vagaRepository.findById(id);
    candidato.setVaga(vaga);
    candidatoRepository.save(candidato);
    attributes.addFlashAttribute("mensagem", "Candidato adicionado com sucesso!");
    return "redirect:/vaga/" + id;
  }

  @DeleteMapping(value = "/deletarCandidato/{id}")
  public String deletarCandidato(@PathVariable("id") long id, RedirectAttributes attributes) {
    Candidato candidato = candidatoRepository.findById(id);
    Vaga vaga = candidato.getVaga();
    String codigoVaga = "" + vaga.getCode();
    candidatoRepository.delete(candidato);

    return "redirect:/" + codigoVaga;
  }

}
