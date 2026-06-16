package com.mundial.marcadores.modelo;

/**
 * CAPA MODELO (objeto de apoyo)
 * -----------------------------
 * Guarda los numeros generales del Mundial que se muestran arriba en la pagina:
 *   - Cuantos partidos ya terminaron
 *   - Cuantos goles se han marcado en total
 *   - Cuantas goleadas ha habido
 *
 * NO necesitas modificar este archivo.
 */
public class EstadisticasMundial {

    private int partidosFinalizados;
    private int totalGoles;
    private int totalGoleadas;

    public int getPartidosFinalizados() {
        return partidosFinalizados;
    }

    public void setPartidosFinalizados(int partidosFinalizados) {
        this.partidosFinalizados = partidosFinalizados;
    }

    public int getTotalGoles() {
        return totalGoles;
    }

    public void setTotalGoles(int totalGoles) {
        this.totalGoles = totalGoles;
    }

    public int getTotalGoleadas() {
        return totalGoleadas;
    }

    public void setTotalGoleadas(int totalGoleadas) {
        this.totalGoleadas = totalGoleadas;
    }
}
