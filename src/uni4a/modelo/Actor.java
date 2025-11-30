package uni4a.modelo;

public class Actor {
	
	private String nombre;
	
	public Actor(String nombre) {
		this.nombre = nombre;
	}
	
	public String getNombre() {
		return nombre;
	}
	
	@Override
	public String toString() {
		return nombre;
	}

}
