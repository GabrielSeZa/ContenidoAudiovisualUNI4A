package uni4a.app;

import uni4a.controlador.ControladorContenido;
import uni4a.vista.ConsolaVista;

public class App {
	

	public static void main(String[] args) {
		
		System.out.println("===== SISTEMA DE CONTENIDO AUDIOVISUAL =====");
		
		ControladorContenido controlador = new ControladorContenido();
		ConsolaVista vista = new ConsolaVista();
		
		
		controlador.cargarDatos();
		
		
		vista.mostrarPeliculas(controlador.getPeliculas());
		vista.mostrarSeries(controlador.getSeries());
		vista.mostrarDocumentales(controlador.getDocumentales());
		vista.mostrarPodcasts(controlador.getPodcasts());
		vista.mostrarTransmisiones(controlador.getTransmisiones());
		
		System.out.println("\n===== FIN DE LA EJECUCION =====");

	}

}
