package com.mundial.marcadores.repositorio;

import com.mundial.marcadores.modelo.Partido;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * CAPA REPOSITORIO
 * ----------------
 * El repositorio es el "puente" entre nuestro programa y la base de datos.
 *
 * Lo mas interesante: NO escribimos el codigo para guardar o buscar.
 * Solo por heredar de JpaRepository ya tenemos gratis metodos como:
 *
 *   - findAll()          -> trae TODOS los partidos
 *   - findById(id)       -> trae UN partido por su id
 *   - save(partido)      -> guarda o actualiza un partido
 *   - deleteById(id)     -> borra un partido
 *
 * NO necesitas modificar este archivo. Spring lo implementa por ti.
 */
@Repository
public interface PartidoRepositorio extends JpaRepository<Partido, Long> {
}
