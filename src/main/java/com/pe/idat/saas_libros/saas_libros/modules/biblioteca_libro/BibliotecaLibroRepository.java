package com.pe.idat.saas_libros.saas_libros.modules.biblioteca_libro;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface BibliotecaLibroRepository extends JpaRepository<BibliotecaLibro, Long> {
    Page<BibliotecaLibro> findByBibliotecaId(Long bibliotecaID, Pageable pageable);
    Page<BibliotecaLibro> findByBibliotecaIdAndLibroGenerosId(Long bibliotecaID, Long generoID, Pageable pageable);
    Optional<BibliotecaLibro> findByBibliotecaIdAndLibroId(Long bibliotecaID, Long libroID);
}
