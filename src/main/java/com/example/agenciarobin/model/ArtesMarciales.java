package com.example.agenciarobin.model;

public class ArtesMarciales extends Ayudante implements Entrenable {

    private int nivelCombate;
    private int disciplina;

    public ArtesMarciales(String codigo, String alias, int aniosExperiencia, int casosResueltos,
                          Heroe heroe, int nivelCombate, int disciplina) {
        super(codigo, alias, aniosExperiencia, casosResueltos, heroe);
        setNivelCombate(nivelCombate);
        setDisciplina(disciplina);
    }

    @Override
    public int calcularPago() {
        return 50000 + 5000 * nivelCombate;
    }

    @Override
    public void entrenar() {
        if (nivelCombate < 10) {
            nivelCombate = nivelCombate + 1;
        }
    }

    public int getNivelCombate() {
        return nivelCombate;
    }

    public void setNivelCombate(int nivelCombate) {
        if (nivelCombate < 1 || nivelCombate > 10) {
            throw new IllegalArgumentException("El nivel debe estar entre 1 y 10");
        }
        this.nivelCombate = nivelCombate;
    }

    public int getDisciplina() {
        return disciplina;
    }

    public void setDisciplina(int disciplina) {
        if (disciplina < 1 || disciplina > 10) {
            throw new IllegalArgumentException("La disciplina debe estar entre 1 y 10");
        }
        this.disciplina = disciplina;
    }

    @Override
    public String getTipo() {
        return "Artes Marciales";
    }
}
