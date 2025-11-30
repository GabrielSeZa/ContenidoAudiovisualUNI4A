package uni4a.servicio;

import java.util.List;

import uni4a.modelo.Pelicula;
import uni4a.modelo.SerieDeTV;
import uni4a.modelo.Documental;
import uni4a.modelo.Podcast;
import uni4a.modelo.TransmisionEnVivo;

public interface IContenidoService {

    List<Pelicula> cargarPeliculas();

    List<SerieDeTV> cargarSeries();

    List<Documental> cargarDocumentales();

    List<Podcast> cargarPodcasts();

    List<TransmisionEnVivo> cargarTransmisiones();
}
