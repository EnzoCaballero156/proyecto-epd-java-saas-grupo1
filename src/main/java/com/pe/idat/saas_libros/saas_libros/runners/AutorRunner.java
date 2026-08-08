package com.pe.idat.saas_libros.saas_libros.runners;

import com.pe.idat.saas_libros.saas_libros.modules.autor.Autor;
import com.pe.idat.saas_libros.saas_libros.modules.autor.AutorRepository;
import com.pe.idat.saas_libros.saas_libros.modules.pais.PaisRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
@Order(2)
public class AutorRunner implements CommandLineRunner {
    private final AutorRepository autorRepository;
    private final PaisRepository paisRepository;

    public AutorRunner(AutorRepository autorRepository, PaisRepository paisRepository) {
        this.autorRepository = autorRepository;
        this.paisRepository = paisRepository;
    }

    @Override
    public void run(String[] args) throws Exception {
        if (autorRepository.count() == 0) {
            List<Autor> data = new ArrayList<>();
            data.add(new Autor(
                    paisRepository.findById(28L).orElseThrow(() -> new RuntimeException("País no encontrado.")),
                    "Fiodor",
                    "Dostoyevski",
                    "30/10/1821"
            ));
            data.add(new Autor(
                    paisRepository.findById(19L).orElseThrow(() -> new RuntimeException("País no encontrado.")),
                    "Dante",
                    "Alighieri",
                    "01/06/1265"
            ));
            data.add(new Autor(
                    paisRepository.findById(28L).orElseThrow(() -> new RuntimeException("País no encontrado.")),
                    "Leo",
                    "Tolstoy",
                    "28/08/1828"
            ));
            data.add(new Autor(
                    paisRepository.findById(14L).orElseThrow(() -> new RuntimeException("País no encontrado.")),
                    "Victor",
                    "Hugo",
                    "26/02/1802"
            ));
            data.add(new Autor(
                    paisRepository.findById(26L).orElseThrow(() -> new RuntimeException("País no encontrado.")),
                    "William",
                    "Shakespeare",
                    "23/04/1564"
            ));
            data.add(new Autor(
                    paisRepository.findById(1L).orElseThrow(() -> new RuntimeException("País no encontrado.")),
                    "Johann Wolfgang",
                    "von Goethe",
                    "28/08/1749"
            ));
            data.add(new Autor(
                    paisRepository.findById(12L).orElseThrow(() -> new RuntimeException("País no encontrado.")),
                    "Miguel",
                    "de Cervantes",
                    "29/09/1547"
            ));
            data.add(new Autor(
                    paisRepository.findById(27L).orElseThrow(() -> new RuntimeException("País no encontrado.")),
                    "Franz",
                    "Kafka",
                    "03/07/1883"
            ));
            data.add(new Autor(
                    paisRepository.findById(28L).orElseThrow(() -> new RuntimeException("País no encontrado.")),
                    "Anton",
                    "Chekhov",
                    "29/01/1860"
            ));
            data.add(new Autor(
                    paisRepository.findById(8L).orElseThrow(() -> new RuntimeException("País no encontrado.")),
                    "Gabriel",
                    "García Márquez",
                    "06/03/1927"
            ));
            data.add(new Autor(
                    paisRepository.findById(19L).orElseThrow(() -> new RuntimeException("País no encontrado.")),
                    "Umberto",
                    "Eco",
                    "05/01/1932"
            ));
            data.add(new Autor(
                    paisRepository.findById(26L).orElseThrow(() -> new RuntimeException("País no encontrado.")),
                    "J.R.R.",
                    "Tolkien",
                    "03/01/1892"
            ));
            data.add(new Autor(
                    paisRepository.findById(13L).orElseThrow(() -> new RuntimeException("País no encontrado.")),
                    "Edgar Allan",
                    "Poe",
                    "19/01/1809"
            ));
            data.add(new Autor(
                    paisRepository.findById(18L).orElseThrow(() -> new RuntimeException("País no encontrado.")),
                    "Oscar",
                    "Wilde",
                    "16/10/1854"
            ));
            data.add(new Autor(
                    paisRepository.findById(7L).orElseThrow(() -> new RuntimeException("País no encontrado.")),
                    "Pablo",
                    "Neruda",
                    "12/07/1904"
            ));
            data.add(new Autor(
                    paisRepository.findById(14L).orElseThrow(() -> new RuntimeException("País no encontrado.")),
                    "Julio",
                    "Verne",
                    "08/02/1828"
            ));
            data.add(new Autor(
                    paisRepository.findById(24L).orElseThrow(() -> new RuntimeException("País no encontrado.")),
                    "Mario",
                    "Vargas Llosa",
                    "28/03/1936"
            ));
            data.add(new Autor(
                    paisRepository.findById(13L).orElseThrow(() -> new RuntimeException("País no encontrado.")),
                    "H.P.",
                    "Lovecraft",
                    "20/08/1890"
            ));
            autorRepository.saveAll(data);
        }
    }
}
