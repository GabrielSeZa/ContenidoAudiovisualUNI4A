package uni4a.vista;

import java.util.List;

import uni4a.modelo.Actor;
import uni4a.modelo.Documental;
import uni4a.modelo.Investigador;
import uni4a.modelo.Pelicula;
import uni4a.modelo.Podcast;
import uni4a.modelo.SerieDeTV;
import uni4a.modelo.Temporada;
import uni4a.modelo.TransmisionEnVivo;

public class ConsolaVista {
	
	//================
	//PELICULAS
	//===============
	
	public void mostrarPeliculas(List<Pelicula> peliculas) {
		System.out.println("\n===== PELICULAS =====");
		
		for (Pelicula p : peliculas) {
			System.out.println("titulo:" + p.getTitulo());
			System.out.println("Duracion:" + p.getDuracionEnMinutos() + " min");
			System.out.println("Genero: " + p.getGenero());
			System.out.println("Estudio: " + p.getEstudio());
			System.out.println("Elenco");
			
			for (Actor a : p.getElenco()) {
				System.out.println(" - " + a.getNombre());
			}
			
			System.out.println("-------------------------");
			
		}
		
	}
	
	//==============
	//SERIES
	//==============
	
	public void mostrarSeries(List<SerieDeTV> series) {
		System.out.println("\n===== SERIES =====");
		
		for (SerieDeTV s : series) {
			System.out.println("Titulo: " + s.getTitulo());
			System.out.println("Genero: " + s.getGenero());
			System.out.println("Duracion " + s.getDuracionEnMinutos() + " min");
			System.out.println("Temporadas: ");
			
			for (Temporada t : s.getTemporadas()) {
				System.out.println(" - " + t);
			}
			
			System.out.println("Total de episodios: " + s.getTotalEpisodios());
			System.out.println("-----------------------");
		}
	}
	
	//==========
	//DOCUMENTALES
	//=========
	
	public void mostrarDocumentales(List<Documental> docs) {
		System.out.println("\n===== DOCUMENTALES ====="); 
		
		for (Documental d : docs) {
			System.out.println("Titulo: " + d.getTitulo());
			System.out.println("Duracion: " + d.getDuracionEnMinutos() + " min");
			System.out.println("Genero: " + d.getGenero());
			System.out.println("Temporalidad: " + d.getTemporalidad());
			System.out.println("Investigadores:");
			
			for (Investigador i : d.getInvestigadores()) {
				System.out.println(" - " + i.getNombre());
				
			}
			
			System.out.println("-------------------------");
		}
	}
	
	//=========
	//PODCASTS
	//=========
	
	public void mostrarPodcasts(List<Podcast> podcasts) {
		System.out.println("\n===== PODCASTS =====");
		
		for (Podcast p : podcasts) {
			
			System.out.println("Titulo: " + p.getTitulo());
			System.out.println("Episodios: ");
			
			for (String e : p.getEpisodios()) {
				System.out.println(" - " + e);
				
			}
			
			System.out.println("-------------------------");
		}
	}
	
	//=============
	//TRANSIMISIONES EN VIVO
	//=============
	
	public void mostrarTransmisiones(List<TransmisionEnVivo> transmisiones) {
		System.out.println("\n===== TRANSMISIONES EN VIVO =====");
		
		for (TransmisionEnVivo t : transmisiones) {
			System.out.println("Titulo: " + t.getTitulo());
			System.out.println("Fecha: " + t.getFecha());
			System.out.println("Duracion: " + t.getDuracionEnMinutos() + " min");
			System.out.println("Genero: " + t.getGenero());
			System.out.println("-----------------------");
		}
	}

}
