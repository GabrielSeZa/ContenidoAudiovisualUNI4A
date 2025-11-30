package uni4a.modelo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


public class Documental extends ContenidoAudiovisual {
	
	private String temporalidad;
	private List<Investigador> investigadores = new ArrayList<>();
	
	public Documental(String titulo, int duracion, String genero, String temporalidad) {
		super(titulo, duracion, genero);
		this.temporalidad = temporalidad;
	}
	
	public String getTemporalidad() {
		return temporalidad;
	}
	
	public void agregarInvestigador(Investigador inv) {
		if (inv != null && !investigadores.contains(inv)) {
			investigadores.add(inv);
		}
	}
	
	public List<Investigador> getInvestigadores() {
		return Collections.unmodifiableList(investigadores);
	}

}
