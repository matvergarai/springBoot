package com.peliculas.repository; // Paquete de la capa de acceso a datos (repositorio)

import com.peliculas.entity.Pelicula; // Modelo que persiste/consulta este repositorio
import jakarta.annotation.PostConstruct; // Marca un método a ejecutar tras construir el bean de Spring
import org.springframework.stereotype.Repository; // Registra la clase como componente de persistencia en el contexto Spring

import java.util.ArrayList; // Lista redimensionable para almacenar las películas en memoria
import java.util.List; // Interfaz de colección ordenada devuelta por findAll
import java.util.Optional; // Contenedor que puede tener o no un Pelicula (evita null en findById)

@Repository // Spring crea una instancia única y la inyecta donde se necesite el repositorio
public class PeliculaRepository { // Implementación en memoria (no usa base de datos en este ejemplo)

    private final List<Pelicula> peliculas = new ArrayList<>(); // Lista mutable pero la referencia del campo es final

    @PostConstruct // Se ejecuta una vez después del constructor y de inyectar dependencias
    public void init() { // Carga datos de ejemplo al arrancar la aplicación
        peliculas.add(new Pelicula(1L, "El Padrino", 1972, "Francis Ford Coppola", "Drama", // Primera película de muestra
                "La historia de la familia Corleone, una de las más poderosas dinastías del crimen organizado en Estados Unidos.")); // Sinopsis

        peliculas.add(new Pelicula(2L, "El Señor de los Anillos: La Comunidad del Anillo", 2001, "Peter Jackson", "Fantasía", // Segunda película
                "Un hobbit recibe un anillo mágico de gran poder y debe emprender un viaje épico para destruirlo.")); // Sinopsis

        peliculas.add(new Pelicula(3L, "Inception", 2010, "Christopher Nolan", "Ciencia Ficción", // Tercera película
                "Un ladrón especializado en extraer secretos del subconsciente es contratado para implantar una idea en la mente de un empresario.")); // Sinopsis

        peliculas.add(new Pelicula(4L, "Pulp Fiction", 1994, "Quentin Tarantino", "Crimen", // Cuarta película
                "Las vidas de dos sicarios, un boxeador, la esposa de un gánster y dos ladrones se entrelazan en historias de violencia y redención.")); // Sinopsis

        peliculas.add(new Pelicula(5L, "Forrest Gump", 1994, "Robert Zemeckis", "Drama", // Quinta película
                "La vida de un hombre con un coeficiente intelectual bajo que, sin proponérselo, participa en los eventos más importantes de la historia de Estados Unidos.")); // Sinopsis
    }

    public List<Pelicula> findAll() { // Devuelve todas las películas almacenadas
        // un cliente podría hacer clear/add y romper el repo):
        // return peliculas;
        return List.copyOf(peliculas); // Lista inmutable: no se puede modificar la colección desde fuera (sí los campos de cada Pelicula)
    }

    public Optional<Pelicula> findById(Long id) { // Busca una película por su identificador
        return peliculas.stream() // Convierte la lista en un flujo para operaciones funcionales
                .filter(p -> p.getId().equals(id)) // Conserva solo el elemento cuyo id coincide con el parámetro
                .findFirst(); // Obtiene el primero que cumple el filtro, o Optional vacío si no hay ninguno
    }
}
