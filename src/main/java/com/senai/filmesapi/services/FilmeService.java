package com.senai.filmesapi.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.senai.filmesapi.entities.Filme;
import com.senai.filmesapi.repositories.FilmeRepository;

@Service
public class FilmeService {
	@Autowired
	private FilmeRepository repository;
	
	public Filme salvar(Filme filme) {
		return repository.save(filme);
	}
	
	public List<Filme> listarTodos(){
		return repository.findAll();
	}
	
	public Filme buscarPorID(Long id) {
		Filme filme = repository.findById(id).orElse(null);
		
		return filme;
	}
	
	
	public Filme atualizar(Long id, Filme cNovo) {
	
		Filme cVelho = repository.findById(id).get();

		cVelho.setTitulo(cNovo.getTitulo());
		cVelho.setDiretor(cNovo.getDiretor());
		cVelho.setGenero(cNovo.getGenero());
		cVelho.setAnoLancamento(cNovo.getAnoLancamento());
		cVelho.setAvaliacao(cNovo.getAvaliacao());
		cVelho.setClassificacaoIndicativa(cNovo.getClassificacaoIndicativa());
		cVelho.setSinopse(cNovo.getSinopse());
		
		return repository.save(cVelho);
	}
	
	public String deletar(Long id) {
		Filme filme = buscarPorID(id);
		
		repository.delete(filme);
		
		return "Filme com a ID " + id + " foi excluído.";
	}
}


