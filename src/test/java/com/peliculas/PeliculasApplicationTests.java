package com.peliculas; // Mismo paquete base que la aplicación bajo prueba

import org.junit.jupiter.api.Test; // Marca un método como caso de prueba ejecutable por JUnit 5
import org.springframework.boot.test.context.SpringBootTest; // Arranca el contexto Spring Boot completo (integración) para los tests

@SpringBootTest // Carga @SpringBootApplication y beans reales; útil para verificar que el wiring no falla
class PeliculasApplicationTests { // Suite mínima de smoke test del arranque del microservicio

    @Test // JUnit ejecuta este método como prueba independiente
    void contextLoads() { // Nombre estándar: si el contexto Spring no levanta, el test falla
    }
}
