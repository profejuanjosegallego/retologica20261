package com.mundial.marcadores.controlador;

import com.mundial.marcadores.modelo.EstadisticasMundial;
import com.mundial.marcadores.modelo.Partido;
import com.mundial.marcadores.modelo.PosicionTabla;
import com.mundial.marcadores.servicio.PartidoServicio;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * CAPA CONTROLADOR
 * ----------------
 * Es la "puerta de entrada" desde el navegador. Recibe las peticiones web
 * (las URL que empiezan por /api) y le pide los datos al servicio.
 *
 * Cada metodo con @GetMapping o @PostMapping responde a una direccion:
 *
 *   GET  /api/partidos            -> lista de partidos (con quien va ganando)
 *   GET  /api/tabla              -> tabla de posiciones
 *   GET  /api/estadisticas       -> numeros generales del Mundial
 *   POST /api/partidos/5/gol?equipo=local  -> suma un gol al partido 5
 *
 * NO necesitas modificar este archivo. Solo conecta el front con el servicio.
 */
@RestController
@RequestMapping("/api")
public class PartidoControlador {

    private final PartidoServicio partidoServicio;

    public PartidoControlador(PartidoServicio partidoServicio) {
        this.partidoServicio = partidoServicio;
    }

    /**
     * Devuelve los partidos. A cada uno le agrega dos datos calculados por
     * el servicio (los ejercicios de los estudiantes):
     *   - "resultado": quien va ganando ("LOCAL", "VISITANTE" o "EMPATE")
     *   - "goleada":   si fue goleada (true / false)
     */
    @GetMapping("/partidos")
    public List<Map<String, Object>> listarPartidos() {
        List<Partido> partidos = partidoServicio.listarPartidos();
        List<Map<String, Object>> respuesta = new ArrayList<>();

        for (Partido partido : partidos) {
            Map<String, Object> fila = new LinkedHashMap<>();
            fila.put("id", partido.getId());
            fila.put("grupo", partido.getGrupo());
            fila.put("equipoLocal", partido.getEquipoLocal());
            fila.put("equipoVisitante", partido.getEquipoVisitante());
            fila.put("banderaLocal", partido.getBanderaLocal());
            fila.put("banderaVisitante", partido.getBanderaVisitante());
            fila.put("golesLocal", partido.getGolesLocal());
            fila.put("golesVisitante", partido.getGolesVisitante());
            fila.put("estado", partido.getEstado());
            fila.put("resultado", partidoServicio.obtenerResultado(partido));
            fila.put("goleada", partidoServicio.hayGoleada(partido));
            respuesta.add(fila);
        }
        return respuesta;
    }

    /**
     * Suma un gol al partido indicado. El parametro "equipo" puede ser
     * "local" o "visitante".
     */
    @PostMapping("/partidos/{id}/gol")
    public Partido anotarGol(@PathVariable Long id, @RequestParam String equipo) {
        return partidoServicio.anotarGol(id, equipo);
    }

    @GetMapping("/tabla")
    public List<PosicionTabla> obtenerTabla() {
        return partidoServicio.calcularTablaPosiciones();
    }

    @GetMapping("/estadisticas")
    public EstadisticasMundial obtenerEstadisticas() {
        return partidoServicio.calcularEstadisticas();
    }
}
