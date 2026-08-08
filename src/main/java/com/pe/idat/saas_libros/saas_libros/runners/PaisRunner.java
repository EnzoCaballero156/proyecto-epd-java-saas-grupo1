package com.pe.idat.saas_libros.saas_libros.runners;

import com.pe.idat.saas_libros.saas_libros.modules.pais.Pais;
import com.pe.idat.saas_libros.saas_libros.modules.pais.PaisRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
@Order(1)
public class PaisRunner implements CommandLineRunner {
    private final PaisRepository paisRepository;

    public PaisRunner(PaisRepository paisRepository) {
        this.paisRepository = paisRepository;
    }

    @Override
    public void run(String[] args) throws Exception {
        if (paisRepository.count() == 0) {
            String[] paises = {
                    "Alemania", "Argentina", "Australia", "Bolivia", "Brasil",
                    "Canadá", "Chile", "Colombia", "Costa Rica", "Ecuador",
                    "El Salvador", "España", "Estados Unidos", "Francia",
                    "Finlandia", "Grecia", "India", "Irlanda", "Italia",
                    "Japón", "México", "Noruega", "Paraguay", "Perú", "Portugal",
                    "Reino Unido", "República Checa", "Rusia", "Uruguay"
            };

            List<Pais> data = new ArrayList<>();

            for (String pais : paises) {
                data.add(new Pais(pais));
            }

            paisRepository.saveAll(data);
        }
    }
}
