package com.arboles.service;

import com.arboles.model.Arbol;
import com.arboles.repository.ArbolRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ArbolService {

    private final ArbolRepository repo;

    public ArbolService(ArbolRepository repo) {
        this.repo = repo;
    }

    public List<Arbol> listar() {
        return repo.findAll();
    }

    public Arbol obtener(int id) {
        return repo.findById(id).orElse(null);
    }

    public void crear(Arbol a) {
        repo.save(a);
    }

    public void actualizar(Arbol a) {
        repo.update(a);
    }

    public void eliminar(int id) {
        repo.delete(id);
    }
}
