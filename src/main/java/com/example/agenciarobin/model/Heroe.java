package com.example.agenciarobin.model;

public class Heroe {

    private String alias;
    private String ciudad;
    private int nivelAmenaza;

    public Heroe(String alias, String ciudad, int nivelAmenaza) {
        setAlias(alias);
        setCiudad(ciudad);
        setNivelAmenaza(nivelAmenaza);
    }

    public String getAlias() {
        return alias;
    }

    public void setAlias(String alias) {
        if (alias == null || alias.trim().isEmpty()) {
            throw new IllegalArgumentException("El alias del heroe no puede estar vacio");
        }
        this.alias = alias.trim();
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        if (ciudad == null || ciudad.trim().isEmpty()) {
            throw new IllegalArgumentException("La ciudad no puede estar vacia, tienes a superman o batman solo pon unooo");
        }
        this.ciudad = ciudad.trim();
    }

    public int getNivelAmenaza() {
        return nivelAmenaza;
    }

    public void setNivelAmenaza(int nivelAmenaza) {
        if (nivelAmenaza < 1 || nivelAmenaza > 5) {
            throw new IllegalArgumentException("debe estar entre 1 y 5");
        }
        this.nivelAmenaza = nivelAmenaza;
    }
}
