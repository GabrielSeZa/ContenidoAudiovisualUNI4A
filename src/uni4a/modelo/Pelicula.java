package uni4a.modelo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


public class Pelicula extends ContenidoAudiovisual {
	
	private String estudio;
	private List<Actor> elenco = new ArrayList<>();
	
	public Pelicula(String titulo, int duracion, String genero, String estudio) {
		super(titulo, duracion, genero);
		this.estudio = estudio;
	}
	
	public String getEstudio() {
		return estudio;
	}
	
	public void agregarActor(Actor actor) {
		if (actor != null && !elenco.contains(actor)) {
			elenco.add(actor);
		}
	}
	
	public List<Actor> getElenco() {
		return Collections.unmodifiableList(elenco);
	}

}
