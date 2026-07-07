package com.pe.idat.saas_libros.saas_libros.repository;

import com.pe.idat.saas_libros.saas_libros.entity.Libro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LibroRepository extends JpaRepository<Libro, Long> {

}
