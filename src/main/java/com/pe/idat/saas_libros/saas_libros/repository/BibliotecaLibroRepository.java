package com.pe.idat.saas_libros.saas_libros.repository;

import com.pe.idat.saas_libros.saas_libros.entity.BibliotecaLibro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BibliotecaLibroRepository extends JpaRepository<BibliotecaLibro, Long> {
    Optional<BibliotecaLibro> findByBibliotecaIdAndLibroId(Long bibliotecaID, Long libroID);
    List<BibliotecaLibro> findByBibliotecaId(Long bibliotecaID);
}
