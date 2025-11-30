package uni4a.test;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import uni4a.controlador.ControladorContenido;
import uni4a.modelo.Pelicula;
import uni4a.modelo.SerieDeTV;
import uni4a.modelo.Documental;
import uni4a.modelo.Podcast;
import uni4a.modelo.TransmisionEnVivo;

import java.util.List;

public class ControladorContenidoTest {

    ControladorContenido controlador = new ControladorContenido();

    @Test
    void testCargarPeliculas() {
        List<Pelicula> lista = controlador.getPeliculas();
        assertNotNull(lista);
        assertTrue(lista.size() > 0);
    }

    @Test
    void testCargarSeries() {
        List<SerieDeTV> lista = controlador.getSeries();
        assertNotNull(lista);
        assertTrue(lista.size() > 0);
    }

    @Test
    void testCargarDocumentales() {
        List<Documental> lista = controlador.getDocumentales();
        assertNotNull(lista);
        assertTrue(lista.size() > 0);
    }

    @Test
    void testCargarPodcasts() {
        List<Podcast> lista = controlador.getPodcasts();
        assertNotNull(lista);
        assertTrue(lista.size() > 0);
    }

    @Test
    void testCargarTransmisiones() {
        List<TransmisionEnVivo> lista = controlador.getTransmisiones();
        assertNotNull(lista);
        assertTrue(lista.size() > 0);
    }
}
