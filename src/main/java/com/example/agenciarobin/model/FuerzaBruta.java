package com.example.agenciarobin.model;

public class FuerzaBruta extends Ayudante implements Entrenable {

    private int resistencia;
    private int manejoArmas;

    public FuerzaBruta(String codigo, String alias, int aniosExperiencia, int casosResueltos,
                       Heroe heroe, int resistencia, int manejoArmas) {
        super(codigo, alias, aniosExperiencia, casosResueltos, heroe);
        setResistencia(resistencia);
        setManejoArmas(manejoArmas);
    }

    @Override
    public int calcularPago() {
        return 45000 + 50 * resistencia;
    }

    @Override
    public void entrenar() {
        if (resistencia + 10 <= 500) {
            resistencia = resistencia + 10;
        } else  {
            resistencia = 500;
        }
    }

    public int getResistencia() {
        return resistencia;
    }

    public void setResistencia(int resistencia) {
        if (resistencia < 50 || resistencia > 500) {
            throw new IllegalArgumentException("debe estar entre 50 y 500");
        }
        this.resistencia = resistencia;
    }

    public int getManejoArmas() {
        return manejoArmas;
    }

    public void setManejoArmas(int manejoArmas) {
        if (manejoArmas < 1 || manejoArmas > 10) {
            throw new IllegalArgumentException("debe estar entre 1 y 10");
        }
        this.manejoArmas = manejoArmas;

    }

        @Override
        public String getTipo() {
            return "Fuerza Bruta";
        }
    }
