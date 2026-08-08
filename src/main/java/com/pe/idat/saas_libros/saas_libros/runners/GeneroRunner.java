package com.pe.idat.saas_libros.saas_libros.runners;

import com.pe.idat.saas_libros.saas_libros.modules.genero.Genero;
import com.pe.idat.saas_libros.saas_libros.modules.genero.GeneroRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
@Order(3)
public class GeneroRunner implements CommandLineRunner {
    private final GeneroRepository generoRepository;

    public GeneroRunner(GeneroRepository generoRepository) {
        this.generoRepository = generoRepository;
    }

    @Override
    public void run(String[] args) throws Exception {
        if (generoRepository.count() == 0) {
            String[] generos = {
                    "Comedia", "Terror", "Novela", "Acción", "Suspenso",
                    "Entretenimiento", "Ciencia ficción", "Fantasía",
                    "Thriller"
            };

            List<Genero> data = new ArrayList<>();

            for (String genero : generos) {
                data.add(new Genero(genero));
            }

            generoRepository.saveAll(data);
        }
    }
}
