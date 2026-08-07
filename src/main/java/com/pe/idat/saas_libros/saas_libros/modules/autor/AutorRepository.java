package com.pe.idat.saas_libros.saas_libros.modules.autor;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AutorRepository extends JpaRepository<Autor, Long> {
    Page<Autor> findAll(Pageable pageable);
    Autor findByNombre(String nombre);
    boolean existsByNombre(String nombre);
}
