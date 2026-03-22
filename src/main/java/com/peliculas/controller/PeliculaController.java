package com.peliculas.controller; // Declara que esta clase pertenece al paquete de controladores REST

import com.peliculas.entity.Pelicula; // Importa la entidad JPA que representa una película
import com.peliculas.service.PeliculaService; // Importa la capa de servicio con la lógica de negocio
import org.springframework.http.ResponseEntity; // Permite devolver respuestas HTTP con cuerpo y código de estado
import org.springframework.web.bind.annotation.GetMapping; // Marca métodos que atienden peticiones HTTP GET
import org.springframework.web.bind.annotation.PathVariable; // Inyecta un segmento de la URL como parámetro
import org.springframework.web.bind.annotation.RequestMapping; // Define el prefijo común de la ruta del controlador
import org.springframework.web.bind.annotation.RestController; // Indica que es un controlador REST (JSON por defecto)

import java.util.List; // Tipo de colección ordenada para devolver listas de películas

@RestController // Spring registra esta clase como bean y serializa las respuestas a JSON
@RequestMapping("/peliculas") // Todas las rutas de este controlador empiezan por /peliculas
public class PeliculaController { // Clase pública que expone la API HTTP de películas

    private final PeliculaService peliculaService; // Dependencia inmutable inyectada por el constructor

    public PeliculaController(PeliculaService peliculaService) { // Constructor para inyección de dependencias
        this.peliculaService = peliculaService; // Asigna el servicio al campo de instancia
    }

    @GetMapping // GET /peliculas — sin path adicional
    public List<Pelicula> obtenerTodas() { // Devuelve todas las películas del sistema
        return peliculaService.obtenerTodas(); // Delega la consulta al servicio/repositorio
    }

    @GetMapping("/{id}") // GET /peliculas/{id} — el id viene en la URL
    public ResponseEntity<Pelicula> obtenerPorId(@PathVariable Long id) { // id se toma del segmento {id}
        return peliculaService.obtenerPorId(id) // Busca la película por clave primaria (devuelve Optional)
                .map(ResponseEntity::ok) // Si existe: HTTP 200 con el cuerpo Pelicula
                .orElse(ResponseEntity.notFound().build()); // Si no existe: HTTP 404 sin cuerpo
    }
}
