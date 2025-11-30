# Sistema de Contenido Audiovisual – Java (Universidad)

Proyecto desarrollado en Java como parte de practicas universitarias.  
El sistema permite cargar y visualizar Peliculas, Series, Documentales, Podcasts y Transmisiones en vivo, a partir de archivos CSV.


## Caracteristicas principales

- Lectura de datos desde archivos **CSV**.
- Modelo basado en clases Java (POO).
- Controlador para gestionar todos los tipos de contenido.
- Vista por consola para mostrar la informacion.
- Uso de 'interfaces' (IContenidoService).
- Pruebas unitarias con 'JUnit 5'.


## Estructura del Proyecto

src/
- uni4a.app/ -> Clase app (main
- uni4a.controlador/ -> ControladorContenido
- uni4a.modelo/ -> Clases Pelicula, SerieDeTV, Documental, Podcast..
- uni4a.servicio/ -> CSVService + IContenidoService

test/
- uni4a.test/ -> Pruebas con JUnit

data/
- peliculas.csv
- series.csv
- documentales.csv
- transmisiones.csv

## Pruebas (JUnit)

Se incluyen pruebas automaticas para verificar:

- Carga correcta de peliculas  
- Carga de series  
- Carga de documentales  
- Carga de podcasts  
- Carga de transmisiones en vivo  

Todas las pruebas se ejecutan desde `CSVServiceTest` y `ControladorContenidoTest`.


## Ejecucion

Para ejecutar el sistema:

1. Se debe asegurar que la carpeta `data/` esté dentro del proyecto.
2. Ejecuta la clase:  
   `App.java`


## Nota

Este proyecto esta desarrollado con fines educativos, como practica de programacion orientada a objetos y manejo de archivos CSV en Java.


