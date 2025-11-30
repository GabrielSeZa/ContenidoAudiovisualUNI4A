package uni4a.servicio;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;

import uni4a.modelo.Actor;
import uni4a.modelo.Documental;
import uni4a.modelo.Investigador;
import uni4a.modelo.Pelicula;
import uni4a.modelo.Podcast;
import uni4a.modelo.SerieDeTV;
import uni4a.modelo.Temporada;
import uni4a.modelo.TransmisionEnVivo;


public class CSVService implements IContenidoService {

    private final String RUTA = "data/";

    // ========================
    // PELÍCULAS
    // ========================
    @Override
    public List<Pelicula> cargarPeliculas() {
        List<Pelicula> lista = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(RUTA + "peliculas.csv"))) {

            br.readLine(); // saltar encabezado
            String linea;

            while ((linea = br.readLine()) != null) {

                if (linea.trim().isEmpty()) continue;

                String[] partes = linea.split(";");

                String titulo = partes[0];
                int duracion = Integer.parseInt(partes[1]);
                String genero = partes[2];
                String estudio = partes[3];

                Pelicula p = new Pelicula(titulo, duracion, genero, estudio);

                // actores separados por |
                String[] actores = partes[4].split("\\|");
                for (String a : actores) {
                    p.agregarActor(new Actor(a));
                }

                lista.add(p);
            }

        } catch (Exception e) {
            System.out.println("Error cargando películas: " + e.getMessage());
        }

        return lista;
    }



    // ========================
    // SERIES
    // ========================
    @Override
    public List<SerieDeTV> cargarSeries() {
        List<SerieDeTV> lista = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(RUTA + "series.csv"))) {

            br.readLine(); // encabezado
            String linea;

            while ((linea = br.readLine()) != null) {

                if (linea.trim().isEmpty()) continue;

                String[] partes = linea.split(";");

                String titulo = partes[0];
                String genero = partes[1];
                int duracion = Integer.parseInt(partes[2]);

                SerieDeTV serie = new SerieDeTV(titulo, duracion, genero, 0);

                String[] temporadasStr = partes[3].split("\\|"); // Temporada 1:10|Temporada 2:10

                for (String t : temporadasStr) {
                    String[] datos = t.split(":"); // ["Temporada 1", "10"]
                    int num = Integer.parseInt(datos[0].replace("Temporada ", "").trim());
                    int eps = Integer.parseInt(datos[1].trim());

                    serie.agregarTemporada(new Temporada(num, eps, 0));
                }

                lista.add(serie);
            }

        } catch (Exception e) {
            System.out.println("Error cargando series: " + e.getMessage());
        }

        return lista;
    }



    // ========================
    // DOCUMENTALES
    // ========================
    @Override
    public List<Documental> cargarDocumentales() {
        List<Documental> lista = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(RUTA + "documentales.csv"))) {

            br.readLine();
            String linea;

            while ((linea = br.readLine()) != null) {

                if (linea.trim().isEmpty()) continue;

                String[] partes = linea.split(";");

                String titulo = partes[0];
                int duracion = Integer.parseInt(partes[1]);
                String genero = partes[2];
                String tema = partes[3];

                Documental d = new Documental(titulo, duracion, genero, tema);

                String[] investigadores = partes[4].split("\\|");

                for (String inv : investigadores) {
                    d.agregarInvestigador(new Investigador(inv, "Desconocido", "General"));
                }

                lista.add(d);
            }

        } catch (Exception e) {
            System.out.println("Error cargando documentales: " + e.getMessage());
        }

        return lista;
    }



    // ========================
    // PODCASTS
    // ========================
    @Override
    public List<Podcast> cargarPodcasts() {
        List<Podcast> lista = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(RUTA + "podcast.csv"))) {

            br.readLine();
            String linea;

            while ((linea = br.readLine()) != null) {

                if (linea.trim().isEmpty()) continue;

                String[] partes = linea.split(";");

                String titulo = partes[0];
                int duracion = Integer.parseInt(partes[1]);
                String genero = partes[2];
                String plataforma = partes[3];

                Podcast p = new Podcast(titulo, duracion, genero, plataforma);

                String[] episodios = partes[4].split("\\|");

                for (String ep : episodios) {
                    p.agregarEpisodio(ep);
                }

                lista.add(p);
            }

        } catch (Exception e) {
            System.out.println("Error cargando podcasts: " + e.getMessage());
        }

        return lista;
    }



    // ========================
    // TRANSMISIONES
    // ========================
    @Override
    public List<TransmisionEnVivo> cargarTransmisiones() {
        List<TransmisionEnVivo> lista = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(RUTA + "transmisiones.csv"))) {

            br.readLine();
            String linea;

            while ((linea = br.readLine()) != null) {

                if (linea.trim().isEmpty()) continue;

                String[] partes = linea.split(";");

                String titulo = partes[0];
                int duracion = Integer.parseInt(partes[1]);
                String genero = partes[2];
                String fecha = partes[3];

                TransmisionEnVivo t = new TransmisionEnVivo(titulo, duracion, genero, fecha);
                lista.add(t);
            }

        } catch (Exception e) {
            System.out.println("Error cargando transmisiones: " + e.getMessage());
        }

        return lista;
    }
    
   
}
