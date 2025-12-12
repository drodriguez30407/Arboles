package com.arboles.repository;

import com.arboles.model.Arbol;
import java.util.List;
import java.util.Optional;

public interface ArbolRepository {
    List<Arbol> findAll();
    Optional<Arbol> findById(int id);
    int save(Arbol a);
    int update(Arbol a);
    int delete(int id);
}
