package com.diamante.motos.service;

import com.diamante.motos.model.Moto;
import com.diamante.motos.repository.MotoRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class MotoService {
    private final MotoRepository repo;
    public MotoService(MotoRepository repo){ this.repo = repo; }

    public List<Moto> listar(){ return repo.findAll(); }
    public Moto salvar(Moto m){ return repo.save(m); }
    public Moto buscar(Long id){ return repo.findById(id).orElseThrow(); }
    public void excluir(Long id){ repo.deleteById(id); }
}
