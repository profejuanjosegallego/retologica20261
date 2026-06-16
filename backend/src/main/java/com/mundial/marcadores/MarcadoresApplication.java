package com.mundial.marcadores;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Clase principal de la aplicacion.
 *
 * Aqui arranca todo. Cuando ejecutas esta clase, Spring Boot:
 *   1. Levanta un servidor web en http://localhost:8080
 *   2. Crea la base de datos en memoria
 *   3. Conecta automaticamente las capas (modelo, repositorio, servicio, controlador)
 *
 * No necesitas modificar este archivo.
 */
@SpringBootApplication
public class MarcadoresApplication {

    public static void main(String[] argumentos) {
        SpringApplication.run(MarcadoresApplication.class, argumentos);
        System.out.println("\n=======================================================");
        System.out.println("  MUNDIAL EN VIVO listo!  Abre:  http://localhost:8080");
        System.out.println("=======================================================\n");
    }
}
