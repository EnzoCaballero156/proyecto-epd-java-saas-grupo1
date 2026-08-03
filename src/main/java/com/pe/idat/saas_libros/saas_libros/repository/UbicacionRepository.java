package com.pe.idat.saas_libros.saas_libros.repository;

import com.pe.idat.saas_libros.saas_libros.entity.Ubicacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UbicacionRepository extends JpaRepository<Ubicacion, Long> {
}
