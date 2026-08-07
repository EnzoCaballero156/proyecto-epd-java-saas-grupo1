package com.pe.idat.saas_libros.saas_libros.modules.biblioteca;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BibliotecaRepository extends JpaRepository<Biblioteca, Long> {
    boolean existsByRazonSocial(String razonSocial);
}
