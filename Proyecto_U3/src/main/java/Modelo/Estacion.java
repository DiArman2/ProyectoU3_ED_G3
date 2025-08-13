package Modelo;

import ArbolBinario.Comparador;

public class Estacion implements Comparador {

    private String nombre;

    public Estacion(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public String toString() {
        return nombre;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Estacion estacion = (Estacion) o;
        return nombre.equalsIgnoreCase(estacion.nombre);
    }

    @Override
    public int hashCode() {
        return nombre.toLowerCase().hashCode();
    }

    @Override
    public boolean igualQue(Object q) {
        if (q == null || !(q instanceof Estacion)) {
            return false;
        }
        Estacion e = (Estacion) q;
        return nombre.equalsIgnoreCase(e.nombre);
    }

    @Override
    public boolean menorQue(Object q) {
        if (q == null || !(q instanceof Estacion)) {
            return false;
        }
        Estacion e = (Estacion) q;
        return nombre.compareToIgnoreCase(e.nombre) < 0;
    }

    @Override
    public boolean menorIgualQue(Object q) {
        return menorQue(q) || igualQue(q);
    }

    @Override
    public boolean mayorQue(Object q) {
        if (q == null || !(q instanceof Estacion)) {
            return false;
        }
        Estacion e = (Estacion) q;
        return nombre.compareToIgnoreCase(e.nombre) > 0;
    }

    @Override
    public boolean mayorIgualQue(Object q) {
        return mayorQue(q) || igualQue(q);
    }

}
