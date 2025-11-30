package uni4a.controlador;

import java.util.List;
import uni4a.modelo.Pelicula;
import uni4a.modelo.SerieDeTV;
import uni4a.modelo.Documental;
import uni4a.modelo.Podcast;
import uni4a.modelo.TransmisionEnVivo;
import uni4a.servicio.CSVService;
import uni4a.servicio.IContenidoService;

public class ControladorContenido {

    private IContenidoService servicio;  
    
    private List<Pelicula> peliculas;
    private List<SerieDeTV> series;
    private List<Documental> documentales;
    private List<Podcast> podcasts;
    private List<TransmisionEnVivo> transmisiones;

    public ControladorContenido() {
        this.servicio = new CSVService();
        cargarDatos();
    }

    public void cargarDatos() {
        peliculas = servicio.cargarPeliculas();
        series = servicio.cargarSeries();
        documentales = servicio.cargarDocumentales();
        podcasts = servicio.cargarPodcasts();
        transmisiones = servicio.cargarTransmisiones();
    }

    public List<Pelicula> getPeliculas() {
        return peliculas;
    }

    public List<SerieDeTV> getSeries() {
        return series;
    }

    public List<Documental> getDocumentales() {
        return documentales;
    }

    public List<Podcast> getPodcasts() {
        return podcasts;
    }

    public List<TransmisionEnVivo> getTransmisiones() {
        return transmisiones;
    }
}
