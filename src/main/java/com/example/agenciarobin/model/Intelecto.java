package com.example.agenciarobin.model;

public class Intelecto extends Ayudante {

    private int nivelEstrategia;
    private int defensa;

    public Intelecto(String codigo, String alias, int aniosExperiencia, int casosResueltos,
                     Heroe heroe, int nivelEstrategia, int defensa) {
        super(codigo, alias, aniosExperiencia, casosResueltos, heroe);
        setNivelEstrategia(nivelEstrategia);
        setDefensa(defensa);
    }

    @Override
    public int calcularPago() {
        return 40000 + 6000 * nivelEstrategia;
    }

    public int getNivelEstrategia() {
        return nivelEstrategia;
    }

    public void setNivelEstrategia(int nivelEstrategia) {
        if (nivelEstrategia < 1 || nivelEstrategia > 10) {
            throw new IllegalArgumentException("debe estar entre 1 y 10");
        }
        this.nivelEstrategia = nivelEstrategia;
    }

    public int getDefensa() {
        return defensa;
    }

    public void setDefensa(int defensa) {
        if (defensa < 1 || defensa > 10) {
            throw new IllegalArgumentException("debe estar entre 1 y 10");
        }
        this.defensa = defensa;
    }

    @Override
    public String getTipo() {
        return "Intelecto";
    }
}
