package com.example.agenciarobin.model;

public class Liderazgo extends Ayudante {

    private int nivelLiderazgo;
    private int agilidad;

    public Liderazgo(String codigo, String alias, int aniosExperiencia, int casosResueltos,
                     Heroe heroe, int nivelLiderazgo, int agilidad) {
        super(codigo, alias, aniosExperiencia, casosResueltos, heroe);
        setNivelLiderazgo(nivelLiderazgo);
        setAgilidad(agilidad);
    }

    @Override
    public int calcularPago() {
        return 35000 + 6000 * nivelLiderazgo;
    }

    public int getNivelLiderazgo() {
        return nivelLiderazgo;
    }

    public void setNivelLiderazgo(int nivelLiderazgo) {
        if (nivelLiderazgo < 1 || nivelLiderazgo > 10) {
            throw new IllegalArgumentException("debe estar entre 1 y 10");
        }
        this.nivelLiderazgo = nivelLiderazgo;
    }

    public int getAgilidad() {
        return agilidad;
    }

    public void setAgilidad(int agilidad) {
        if (agilidad < 1 || agilidad > 10) {
            throw new IllegalArgumentException("debe estar entre 1 y 10");
        }
        this.agilidad = agilidad;
    }

    @Override
    public String getTipo() {
        return "Liderazgo";
    }
}
