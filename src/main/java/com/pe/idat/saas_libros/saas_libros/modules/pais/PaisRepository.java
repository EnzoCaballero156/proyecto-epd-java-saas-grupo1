package com.pe.idat.saas_libros.saas_libros.modules.pais;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PaisRepository extends JpaRepository<Pais, Long> {
    Page<Pais> findAll(Pageable pageable);
    Pais findByNombre(String nombre);
    boolean existsByNombre(String nombre);
}
