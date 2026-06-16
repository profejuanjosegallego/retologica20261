package com.mundial.marcadores.modelo;

/**
 * CAPA MODELO (objeto de apoyo)
 * -----------------------------
 * Esta clase NO se guarda en la base de datos. Sirve para representar
 * una fila de la TABLA DE POSICIONES de un equipo:
 *
 *   Equipo | PJ | G | E | P | GF | GC | DG | Puntos
 *
 * El servicio va a crear un PosicionTabla por cada equipo y lo va llenando
 * partido por partido.
 *
 * NO necesitas modificar este archivo.
 */
public class PosicionTabla {

    private String equipo;
    private String bandera;
    private int partidosJugados;
    private int ganados;
    private int empatados;
    private int perdidos;
    private int golesAFavor;
    private int golesEnContra;
    private int puntos;

    public PosicionTabla(String equipo, String bandera) {
        this.equipo = equipo;
        this.bandera = bandera;
    }

    // La diferencia de goles se calcula sola a partir de los otros datos
    public int getDiferenciaGoles() {
        return golesAFavor - golesEnContra;
    }

    public String getEquipo() {
        return equipo;
    }

    public String getBandera() {
        return bandera;
    }

    public int getPartidosJugados() {
        return partidosJugados;
    }

    public void setPartidosJugados(int partidosJugados) {
        this.partidosJugados = partidosJugados;
    }

    public int getGanados() {
        return ganados;
    }

    public void setGanados(int ganados) {
        this.ganados = ganados;
    }

    public int getEmpatados() {
        return empatados;
    }

    public void setEmpatados(int empatados) {
        this.empatados = empatados;
    }

    public int getPerdidos() {
        return perdidos;
    }

    public void setPerdidos(int perdidos) {
        this.perdidos = perdidos;
    }

    public int getGolesAFavor() {
        return golesAFavor;
    }

    public void setGolesAFavor(int golesAFavor) {
        this.golesAFavor = golesAFavor;
    }

    public int getGolesEnContra() {
        return golesEnContra;
    }

    public void setGolesEnContra(int golesEnContra) {
        this.golesEnContra = golesEnContra;
    }

    public int getPuntos() {
        return puntos;
    }

    public void setPuntos(int puntos) {
        this.puntos = puntos;
    }
}
