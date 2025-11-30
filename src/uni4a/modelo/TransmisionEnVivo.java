package uni4a.modelo;

public class TransmisionEnVivo extends ContenidoAudiovisual {
	
	private String fecha;
	
	public TransmisionEnVivo(String titulo, int duracion, String genero, String fecha) {
		super(titulo, duracion, genero);
		this.fecha = fecha;
	}
	
	public String getFecha() {
		return fecha;
		
	}

}
