package com.erhemunerar.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.erhemunerar.domain.Endereco;
import com.erhemunerar.repository.EnderecoRepo;

@Service
public class EnderecoServiceImpl implements EnderecoService {

	private EnderecoRepo enderecoRepo;

	public EnderecoServiceImpl(EnderecoRepo enderecoRepo) {
		this.enderecoRepo = enderecoRepo;
	}

	@Override
	public Endereco save(Endereco endereco) {
		endereco.setCreatedAt(LocalDateTime.now());
		return enderecoRepo.save(endereco);
	}

	@Override
	public Endereco findById(Long id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Endereco> findAll() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void deleteById(Long id) {
		// TODO Auto-generated method stub
		
	}

}
