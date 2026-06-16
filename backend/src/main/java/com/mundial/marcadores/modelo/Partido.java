package com.mundial.marcadores.modelo;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

/**
 * CAPA MODELO
 * -----------
 * Un "modelo" representa una cosa del mundo real dentro de nuestro programa.
 * En este caso un Partido de futbol del Mundial.
 *
 * Cada atributo de esta clase se convierte en una columna de la base de datos.
 * La anotacion @Entity le dice a Spring: "guarda esto en la base de datos".
 *
 * NO necesitas modificar este archivo. Solo entiende que datos tiene un partido.
 */
@Entity
public class Partido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String grupo;              // Grupo del Mundial, por ejemplo "Grupo A"
    private String equipoLocal;        // Nombre del equipo local
    private String equipoVisitante;    // Nombre del equipo visitante
    private String banderaLocal;       // Emoji de la bandera local
    private String banderaVisitante;   // Emoji de la bandera visitante
    private int golesLocal;            // Goles del equipo local
    private int golesVisitante;        // Goles del equipo visitante
    private String estado;             // "PROGRAMADO", "EN_JUEGO" o "FINALIZADO"

    // Constructor vacio: lo necesita Spring para crear partidos automaticamente
    public Partido() {
    }

    public Partido(String grupo, String equipoLocal, String equipoVisitante,
                   String banderaLocal, String banderaVisitante,
                   int golesLocal, int golesVisitante, String estado) {
        this.grupo = grupo;
        this.equipoLocal = equipoLocal;
        this.equipoVisitante = equipoVisitante;
        this.banderaLocal = banderaLocal;
        this.banderaVisitante = banderaVisitante;
        this.golesLocal = golesLocal;
        this.golesVisitante = golesVisitante;
        this.estado = estado;
    }

    // ----- Getters y Setters: permiten leer y cambiar los datos -----

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getGrupo() {
        return grupo;
    }

    public void setGrupo(String grupo) {
        this.grupo = grupo;
    }

    public String getEquipoLocal() {
        return equipoLocal;
    }

    public void setEquipoLocal(String equipoLocal) {
        this.equipoLocal = equipoLocal;
    }

    public String getEquipoVisitante() {
        return equipoVisitante;
    }

    public void setEquipoVisitante(String equipoVisitante) {
        this.equipoVisitante = equipoVisitante;
    }

    public String getBanderaLocal() {
        return banderaLocal;
    }

    public void setBanderaLocal(String banderaLocal) {
        this.banderaLocal = banderaLocal;
    }

    public String getBanderaVisitante() {
        return banderaVisitante;
    }

    public void setBanderaVisitante(String banderaVisitante) {
        this.banderaVisitante = banderaVisitante;
    }

    public int getGolesLocal() {
        return golesLocal;
    }

    public void setGolesLocal(int golesLocal) {
        this.golesLocal = golesLocal;
    }

    public int getGolesVisitante() {
        return golesVisitante;
    }

    public void setGolesVisitante(int golesVisitante) {
        this.golesVisitante = golesVisitante;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}
