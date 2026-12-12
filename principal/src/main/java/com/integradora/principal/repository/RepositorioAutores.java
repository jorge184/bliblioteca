package com.integradora.principal.repository;

import com.integradora.principal.entity.Autor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface RepositorioAutores extends JpaRepository<Autor, Long> {
    @Query("select autor from Autor autor order by autor.id")
    List<Autor> listarEnOrdenDeRegistro();
}
