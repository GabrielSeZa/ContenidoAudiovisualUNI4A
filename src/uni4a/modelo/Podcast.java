package uni4a.modelo;


import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Podcast extends ContenidoAudiovisual {

    private String plataforma;
    private List<String> episodios;

    public Podcast(String titulo, int duracionEnMinutos, String genero, String plataforma) {
        super(titulo, duracionEnMinutos, genero);
        this.plataforma = plataforma;
        this.episodios = new ArrayList<>();
    }

    public String getPlataforma() {
        return plataforma;
    }

    public void setPlataforma(String plataforma) {
        this.plataforma = plataforma;
    }

    public void agregarEpisodio(String nombre) {
        if (nombre != null && !nombre.isEmpty()) {
            episodios.add(nombre);
        }
    }

    public List<String> getEpisodios() {
        return Collections.unmodifiableList(episodios);
    
    }


}
