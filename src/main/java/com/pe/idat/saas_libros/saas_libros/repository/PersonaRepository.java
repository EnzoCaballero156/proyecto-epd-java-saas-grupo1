package com.pe.idat.saas_libros.saas_libros.repository;

import com.pe.idat.saas_libros.saas_libros.entity.Persona;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PersonaRepository extends JpaRepository<Persona, Long> {
    Optional<Persona> findByEmail(String email);

    boolean existsByEmail(String email);
}
