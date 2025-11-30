package uni4a.test;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import uni4a.servicio.CSVService;
import uni4a.modelo.Pelicula;
import uni4a.modelo.SerieDeTV;
import uni4a.modelo.Documental;
import uni4a.modelo.Podcast;
import uni4a.modelo.TransmisionEnVivo;

import java.util.List;

public class CSVServiceTest {

    CSVService servicio = new CSVService();

    @Test
    void testCargarPeliculas() {
        List<Pelicula> lista = servicio.cargarPeliculas();
        assertNotNull(lista);
        assertTrue(lista.size() > 0);
    }

    @Test
    void testCargarSeries() {
        List<SerieDeTV> lista = servicio.cargarSeries();
        assertNotNull(lista);
        assertTrue(lista.size() > 0);
    }

    @Test
    void testCargarDocumentales() {
        List<Documental> lista = servicio.cargarDocumentales();
        assertNotNull(lista);
        assertTrue(lista.size() > 0);
    }

    @Test
    void testCargarPodcasts() {
        List<Podcast> lista = servicio.cargarPodcasts();
        assertNotNull(lista);
        assertTrue(lista.size() > 0);
    }

    @Test
    void testCargarTransmisiones() {
        List<TransmisionEnVivo> lista = servicio.cargarTransmisiones();
        assertNotNull(lista);
        assertTrue(lista.size() > 0);
    }
}
