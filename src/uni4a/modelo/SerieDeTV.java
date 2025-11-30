package uni4a.modelo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SerieDeTV extends ContenidoAudiovisual {

    private int temporadas;  
    private List<Temporada> listaTemporadas;  

    public SerieDeTV(String titulo, int duracionEnMinutos, String genero, int temporadas) {
        super(titulo, duracionEnMinutos, genero);
        this.temporadas = temporadas;
        this.listaTemporadas = new ArrayList<>();
    }

    public void agregarTemporada(Temporada t) {
        if (t != null) listaTemporadas.add(t);
    }

    public List<Temporada> getTemporadas() {
        return Collections.unmodifiableList(listaTemporadas);
    }

    
    public int getTemporadasDeclaradas() {
        return temporadas;
    }

    public int getTotalEpisodios() {
        return listaTemporadas.stream()
                .mapToInt(Temporada::getCantidadEpisodios)
                .sum();
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("===== SERIE =====");
        System.out.println("Título: " + getTitulo());
        System.out.println("Género: " + getGenero());
        System.out.println("Duración: " + getDuracionEnMinutos() + " min");
        System.out.println("Temporadas declaradas (CSV): " + temporadas);
        System.out.println("Temporadas registradas: " + listaTemporadas.size());

        for (Temporada t : listaTemporadas) {
            System.out.println(" - " + t);
        }
    }
}
