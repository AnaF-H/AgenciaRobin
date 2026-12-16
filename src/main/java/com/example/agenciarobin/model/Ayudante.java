package com.example.agenciarobin.model;

public abstract class Ayudante {

    public static final String[] ESTADOS = {"Reclutado", "En misión", "Retirado"};

    private String codigo;
    private String alias;
    private int aniosExperiencia;
    private int casosResueltos;
    private String estado;
    private Heroe heroe;

    public Ayudante(String codigo, String alias, int aniosExperiencia,
                    int casosResueltos, Heroe heroe) {
        if (codigo == null || !codigo.matches("AYU-[0-9]{3}")) {
            throw new IllegalArgumentException("El cdigo debe tener si o si el formato AYU-000, pon eso de nuevo e intenta");
        }
        this.codigo = codigo;
        setAlias(alias);
        setAniosExperiencia(aniosExperiencia);
        setCasosResueltos(casosResueltos);
        setHeroe(heroe);
        this.estado = ESTADOS[0];
    }

    public abstract int calcularPago();

    public abstract String getTipo();

    public String getCodigo() {
        return codigo;
    }

    public String getAlias() {
        return alias;
    }

    public void setAlias(String alias) {
        if (alias == null || alias.trim().isEmpty()) {
            throw new IllegalArgumentException("El alias no puede estar vacio");
        }
        this.alias = alias.trim();
    }

    public int getAniosExperiencia() {
        return aniosExperiencia;
    }

    public void setAniosExperiencia(int aniosExperiencia) {
        if (aniosExperiencia < 0 || aniosExperiencia > 30) {
            throw new IllegalArgumentException("Los años de experiencia deben estar entre 0 y 30");
        }
        this.aniosExperiencia = aniosExperiencia;
    }

    public int getCasosResueltos() {
        return casosResueltos;
    }

    public void setCasosResueltos(int casosResueltos) {
        if (casosResueltos < 0 || casosResueltos > 500) {
            throw new IllegalArgumentException("Loos casos resueltos deben estar entre 0 y 500");
        }
        this.casosResueltos = casosResueltos;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        for (String e : ESTADOS) {
            if (e.equals(estado)) {
                this.estado = estado;
                return;
            }
        }
        throw new IllegalArgumentException("El estado tiene 3, reclutado, en mision o retirado, elige una de esas");
    }

    public Heroe getHeroe() {
        return heroe;
    }

    public void setHeroe(Heroe heroe) {
        if (heroe == null) {
            throw new IllegalArgumentException("Debe seleccionar un heroe");
        }
        this.heroe = heroe;
    }
}