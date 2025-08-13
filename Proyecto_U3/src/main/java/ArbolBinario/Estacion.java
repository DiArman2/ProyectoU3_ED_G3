package ArbolBinario;

public class Estacion implements Comparador {

    private String nombre;

    public Estacion(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    @Override
    public boolean igualQue(Object q) {
        if (q instanceof Estacion) {
            return nombre.equalsIgnoreCase(((Estacion) q).nombre);
        }
        return false;
    }

    @Override
    public boolean menorQue(Object q) {
        if (q instanceof Estacion) {
            return nombre.compareToIgnoreCase(((Estacion) q).nombre) < 0;
        }
        return false;
    }

    @Override
    public boolean menorIgualQue(Object q) {
        if (q instanceof Estacion) {
            return nombre.compareToIgnoreCase(((Estacion) q).nombre) <= 0;
        }
        return false;
    }

    @Override
    public boolean mayorQue(Object q) {
        if (q instanceof Estacion) {
            return nombre.compareToIgnoreCase(((Estacion) q).nombre) > 0;
        }
        return false;
    }

    @Override
    public boolean mayorIgualQue(Object q) {
        if (q instanceof Estacion) {
            return nombre.compareToIgnoreCase(((Estacion) q).nombre) >= 0;
        }
        return false;
    }

    @Override
    public String toString() {
        return nombre;
    }
}
