package com.peliculas.entity; // Paquete donde vive el modelo de dominio (entidad película)

public class Pelicula { // Clase que representa una película en la aplicación (POJO / bean)

    private Long id; // Identificador único de la película (clave primaria en persistencia)
    private String titulo; // Nombre de la película
    private int anio; // Año de estreno o producción
    private String director; // Persona que dirigió la película
    private String genero; // Categoría (drama, comedia, etc.)
    private String sinopsis; // Resumen o descripción breve del argumento

    public Pelicula() { // Constructor sin argumentos (requerido por frameworks como JPA/Jackson)
    }

    public Pelicula(Long id, String titulo, int anio, String director, String genero, String sinopsis) { // Constructor con todos los campos
        this.id = id; // Asigna el id recibido al atributo de instancia
        this.titulo = titulo; // Asigna el título
        this.anio = anio; // Asigna el año
        this.director = director; // Asigna el director
        this.genero = genero; // Asigna el género
        this.sinopsis = sinopsis; // Asigna la sinopsis
    }

    public Long getId() { // Getter: expone el valor de id (lectura)
        return id; // Devuelve el identificador almacenado
    }

    public void setId(Long id) { // Setter: permite modificar id desde fuera de la clase
        this.id = id; // Actualiza el campo id con el parámetro
    }

    public String getTitulo() { // Getter del título
        return titulo; // Devuelve el título actual
    }

    public void setTitulo(String titulo) { // Setter del título
        this.titulo = titulo; // Guarda el nuevo título
    }

    public int getAnio() { // Getter del año
        return anio; // Devuelve el año
    }

    public void setAnio(int anio) { // Setter del año
        this.anio = anio; // Actualiza el año
    }

    public String getDirector() { // Getter del director
        return director; // Devuelve el nombre del director
    }

    public void setDirector(String director) { // Setter del director
        this.director = director; // Actualiza el director
    }

    public String getGenero() { // Getter del género
        return genero; // Devuelve el género
    }

    public void setGenero(String genero) { // Setter del género
        this.genero = genero; // Actualiza el género
    }

    public String getSinopsis() { // Getter de la sinopsis
        return sinopsis; // Devuelve el texto de la sinopsis
    }

    public void setSinopsis(String sinopsis) { // Setter de la sinopsis
        this.sinopsis = sinopsis; // Actualiza la sinopsis
    }
}
