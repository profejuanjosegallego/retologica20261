package com.mundial.marcadores.servicio;

import com.mundial.marcadores.modelo.EstadisticasMundial;
import com.mundial.marcadores.modelo.Partido;
import com.mundial.marcadores.modelo.PosicionTabla;
import com.mundial.marcadores.repositorio.PartidoRepositorio;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * ============================================================================
 *  CAPA SERVICIO  -->  AQUI TRABAJAN USTEDES
 * ============================================================================
 *
 * El SERVICIO contiene la LOGICA del negocio: las reglas del futbol.
 * El controlador (capa web) le pide datos al servicio, y el servicio usa
 * el repositorio para leer/guardar partidos.
 *
 *      Controlador  ->  Servicio  ->  Repositorio  ->  Base de datos
 *
 * Tienen 5 EJERCICIOS marcados con la palabra "EJERCICIO".
 * Cada uno dice exactamente que deben hacer. Solo necesitan IF y WHILE.
 *
 *   - EJERCICIO 1, 2 y 3 -> usan CONDICIONES (if / else)
 *   - EJERCICIO 4 y 5    -> usan CICLOS (while)
 *
 * Mientras no completen los ejercicios la app FUNCIONA igual, pero la tabla
 * de posiciones y las estadisticas apareceran en cero. A medida que los
 * resuelven, la pagina se va llenando de informacion. Animo!
 * ============================================================================
 */
@Service
public class PartidoServicio {

    private final PartidoRepositorio partidoRepositorio;

    // Spring nos "inyecta" el repositorio automaticamente por el constructor
    public PartidoServicio(PartidoRepositorio partidoRepositorio) {
        this.partidoRepositorio = partidoRepositorio;
    }

    /**
     * Devuelve la lista de todos los partidos. (Ya esta hecho, no lo toquen.)
     */
    public List<Partido> listarPartidos() {
        return partidoRepositorio.findAll();
    }

    /**
     * Suma un gol al equipo indicado de un partido. (Ya esta hecho.)
     * Lo usa el boton "+ GOL" de la pagina.
     */
    public Partido anotarGol(Long idPartido, String equipo) {
        Partido partido = partidoRepositorio.findById(idPartido).orElse(null);
        if (partido == null) {
            return null;
        }
        if (equipo.equals("local")) {
            partido.setGolesLocal(partido.getGolesLocal() + 1);
        } else {
            partido.setGolesVisitante(partido.getGolesVisitante() + 1);
        }
        partido.setEstado("EN_JUEGO");
        return partidoRepositorio.save(partido);
    }


    // ========================================================================
    //  EJERCICIO 1  (CONDICIONES con if)
    // ========================================================================
    /**
     * Debe decir QUIEN VA GANANDO el partido. Devuelve un texto:
     *
     *   - "LOCAL"     si el equipo local tiene MAS goles que el visitante
     *   - "VISITANTE" si el equipo visitante tiene MAS goles que el local
     *   - "EMPATE"    si los dos tienen la MISMA cantidad de goles
     *
     * PISTA: usa  partido.getGolesLocal()  y  partido.getGolesVisitante()
     *        y compara con  >  ,  <  o  ==
     */
    public String obtenerResultado(Partido partido) {
        int golesLocal = partido.getGolesLocal();
        int golesVisitante = partido.getGolesVisitante();

        // ----------------- ESCRIBE TU CODIGO AQUI ABAJO -----------------
        // TODO ESTUDIANTE: usa if / else if / else para devolver
        //                  "LOCAL", "VISITANTE" o "EMPATE".

        return "EMPATE"; // <- Cambia esto. Es solo un valor temporal.
        // ---------------------------------------------------------------
    }


    // ========================================================================
    //  EJERCICIO 2  (CONDICIONES con if)
    // ========================================================================
    /**
     * En el futbol los PUNTOS de un equipo en un partido son:
     *
     *   - 3 puntos  si GANO  (metio mas goles de los que recibio)
     *   - 1 punto   si EMPATO (mismos goles a favor y en contra)
     *   - 0 puntos  si PERDIO (recibio mas goles de los que metio)
     *
     * Recibe los goles a favor y los goles en contra de UN equipo y
     * debe devolver los puntos (3, 1 o 0).
     *
     * PISTA: compara  golesAFavor  con  golesEnContra.
     */
    public int calcularPuntos(int golesAFavor, int golesEnContra) {

        // ----------------- ESCRIBE TU CODIGO AQUI ABAJO -----------------
        // TODO ESTUDIANTE: usa if / else if / else para devolver 3, 1 o 0.

        return 0; // <- Cambia esto. Es solo un valor temporal.
        // ---------------------------------------------------------------
    }


    // ========================================================================
    //  EJERCICIO 3  (CONDICION con if)
    // ========================================================================
    /**
     * Una GOLEADA es cuando un equipo le gana al otro por 3 goles o mas
     * de diferencia (ejemplo: 5-1, 3-0, 4-0...).
     *
     * Debe devolver  true  si el partido fue goleada, o  false  si no.
     *
     * PISTA 1: la diferencia es la RESTA de los goles, pero puede salir
     *          negativa. Para volverla positiva usa Math.abs(...).
     *          Ejemplo:  int diferencia = Math.abs(golesLocal - golesVisitante);
     * PISTA 2: luego pregunta con un if si esa diferencia es mayor o igual a 3.
     */
    public boolean hayGoleada(Partido partido) {
        int golesLocal = partido.getGolesLocal();
        int golesVisitante = partido.getGolesVisitante();

        // ----------------- ESCRIBE TU CODIGO AQUI ABAJO -----------------
        // TODO ESTUDIANTE: calcula la diferencia y devuelve true o false.

        return false; // <- Cambia esto. Es solo un valor temporal.
        // ---------------------------------------------------------------
    }


    // ========================================================================
    //  EJERCICIO 4  (CICLO con while)
    // ========================================================================
    /**
     * Debe CONTAR cuantos partidos ya estan FINALIZADOS.
     *
     * Recibe una lista de partidos. Un partido esta finalizado cuando
     * su estado es igual a "FINALIZADO".
     *
     * PISTA: recorre la lista con un while usando un indice (posicion).
     *
     *   int posicion = 0;
     *   while (posicion < partidos.size()) {
     *        Partido partido = partidos.get(posicion);
     *        // aqui preguntas con un if si el estado es "FINALIZADO"
     *        // y si lo es, le sumas 1 al contador
     *        posicion = posicion + 1;   // muy importante para no quedar en ciclo infinito
     *   }
     *
     * Para comparar textos usa .equals(...) asi:
     *   partido.getEstado().equals("FINALIZADO")
     */
    public int contarPartidosFinalizados(List<Partido> partidos) {
        int contador = 0;

        // ----------------- ESCRIBE TU CODIGO AQUI ABAJO -----------------
        // TODO ESTUDIANTE: usa un while para recorrer la lista y contar
        //                  los partidos cuyo estado sea "FINALIZADO".


        // ---------------------------------------------------------------

        return contador;
    }


    // ========================================================================
    //  EJERCICIO 5  (CICLO con while)
    // ========================================================================
    /**
     * Debe SUMAR todos los goles del Mundial: los del local MAS los del
     * visitante de TODOS los partidos.
     *
     * PISTA: recorre la lista con un while (igual que el ejercicio 4) y por
     *        cada partido suma  golesLocal + golesVisitante  al total.
     *
     *   int total = 0;
     *   int posicion = 0;
     *   while (posicion < partidos.size()) {
     *        Partido partido = partidos.get(posicion);
     *        total = total + partido.getGolesLocal() + partido.getGolesVisitante();
     *        posicion = posicion + 1;
     *   }
     */
    public int calcularTotalGoles(List<Partido> partidos) {
        int total = 0;

        // ----------------- ESCRIBE TU CODIGO AQUI ABAJO -----------------
        // TODO ESTUDIANTE: usa un while para sumar todos los goles.


        // ---------------------------------------------------------------

        return total;
    }


    // ========================================================================
    //  CODIGO DEL PROFESOR (ya esta listo, NO hay que tocarlo)
    //  Usa los metodos que los estudiantes completan arriba para armar
    //  la tabla de posiciones y las estadisticas que se ven en la pagina.
    // ========================================================================

    /**
     * Construye la tabla de posiciones usando obtenerResultado() y
     * calcularPuntos(). Si esos ejercicios no estan resueltos, la tabla
     * mostrara todo en cero.
     */
    public List<PosicionTabla> calcularTablaPosiciones() {
        List<Partido> partidos = partidoRepositorio.findAll();
        List<PosicionTabla> tabla = new ArrayList<>();

        for (Partido partido : partidos) {
            // Solo cuentan los partidos que ya terminaron
            if (!partido.getEstado().equals("FINALIZADO")) {
                continue;
            }

            PosicionTabla filaLocal = buscarOCrearFila(tabla, partido.getEquipoLocal(), partido.getBanderaLocal());
            PosicionTabla filaVisitante = buscarOCrearFila(tabla, partido.getEquipoVisitante(), partido.getBanderaVisitante());

            int golesLocal = partido.getGolesLocal();
            int golesVisitante = partido.getGolesVisitante();

            acumularPartido(filaLocal, golesLocal, golesVisitante);
            acumularPartido(filaVisitante, golesVisitante, golesLocal);
        }

        // Ordena la tabla de mayor a menor puntaje (y por diferencia de goles)
        tabla.sort((a, b) -> {
            if (b.getPuntos() != a.getPuntos()) {
                return b.getPuntos() - a.getPuntos();
            }
            return b.getDiferenciaGoles() - a.getDiferenciaGoles();
        });

        return tabla;
    }

    private void acumularPartido(PosicionTabla fila, int golesAFavor, int golesEnContra) {
        fila.setPartidosJugados(fila.getPartidosJugados() + 1);
        fila.setGolesAFavor(fila.getGolesAFavor() + golesAFavor);
        fila.setGolesEnContra(fila.getGolesEnContra() + golesEnContra);

        // Usa el EJERCICIO 2 de los estudiantes
        fila.setPuntos(fila.getPuntos() + calcularPuntos(golesAFavor, golesEnContra));

        if (golesAFavor > golesEnContra) {
            fila.setGanados(fila.getGanados() + 1);
        } else if (golesAFavor == golesEnContra) {
            fila.setEmpatados(fila.getEmpatados() + 1);
        } else {
            fila.setPerdidos(fila.getPerdidos() + 1);
        }
    }

    private PosicionTabla buscarOCrearFila(List<PosicionTabla> tabla, String equipo, String bandera) {
        for (PosicionTabla fila : tabla) {
            if (fila.getEquipo().equals(equipo)) {
                return fila;
            }
        }
        PosicionTabla nueva = new PosicionTabla(equipo, bandera);
        tabla.add(nueva);
        return nueva;
    }

    /**
     * Calcula las estadisticas generales usando los ejercicios 3, 4 y 5.
     */
    public EstadisticasMundial calcularEstadisticas() {
        List<Partido> partidos = partidoRepositorio.findAll();
        EstadisticasMundial estadisticas = new EstadisticasMundial();

        // Usa el EJERCICIO 4
        estadisticas.setPartidosFinalizados(contarPartidosFinalizados(partidos));
        // Usa el EJERCICIO 5
        estadisticas.setTotalGoles(calcularTotalGoles(partidos));

        // Cuenta las goleadas usando el EJERCICIO 3
        int goleadas = 0;
        for (Partido partido : partidos) {
            if (hayGoleada(partido)) {
                goleadas = goleadas + 1;
            }
        }
        estadisticas.setTotalGoleadas(goleadas);

        return estadisticas;
    }
}
