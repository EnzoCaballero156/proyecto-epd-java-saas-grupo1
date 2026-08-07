package com.pe.idat.saas_libros.saas_libros.modules.pais;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PaisRepository extends JpaRepository<Pais, Long> {
    Pais findByNombre(String nombre);

    boolean existsByNombre(String nombre);
}
