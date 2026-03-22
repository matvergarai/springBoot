package com.peliculas.service; // Capa de lógica de negocio (orquesta repositorios; aquí irían reglas más allá del CRUD simple)

import com.peliculas.entity.Pelicula; // Modelo de dominio que expone al controlador
import com.peliculas.repository.PeliculaRepository; // Abstracción del origen de datos (en memoria en este proyecto)
import org.springframework.stereotype.Service; // Registra el bean como componente @Service en el contenedor Spring

import java.util.List; // Colección devuelta al listar todas las películas
import java.util.Optional; // Encapsula el resultado de búsqueda por id sin usar null

@Service // Spring inyecta esta clase donde se declare PeliculaService en el constructor
public class PeliculaService { // Fachada de negocio usada por PeliculaController

    private final PeliculaRepository peliculaRepository; // Dependencia al repositorio (inmutable)

    public PeliculaService(PeliculaRepository peliculaRepository) { // Inyección por constructor (recomendada en Spring)
        this.peliculaRepository = peliculaRepository; // Asigna el repositorio inyectado
    }

    public List<Pelicula> obtenerTodas() { // Caso de uso: listar catálogo completo
        return peliculaRepository.findAll(); // Delegación al repositorio (lista de solo lectura vía List.copyOf en el repo)
    }

    public Optional<Pelicula> obtenerPorId(Long id) { // Caso de uso: detalle por identificador
        return peliculaRepository.findById(id); // Delegación; vacío si el id no existe
    }
}
