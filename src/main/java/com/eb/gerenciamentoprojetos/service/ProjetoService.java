package com.eb.gerenciamentoprojetos.service;

import com.eb.gerenciamentoprojetos.entity.Projeto;
import com.eb.gerenciamentoprojetos.repository.ProjetoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProjetoService {

    @Autowired
    private ProjetoRepository projetoRepository;

    public List<Projeto> listarTodos() {
        return projetoRepository.findAll();
    }

    public Optional<Projeto> buscarPorId(Long id) {
        return projetoRepository.findById(id);
    }

    public Projeto criar(Projeto projeto) {
        return projetoRepository.save(projeto);
    }

    public void deletarPorId(Long id) {
        projetoRepository.deleteById(id);
    }
}
