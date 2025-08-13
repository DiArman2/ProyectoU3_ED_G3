package Modelo;

public class ModeloVentanaAdmin {

    private String nuevaStacion, EliminarStacion, editar;

    public ModeloVentanaAdmin(String nuevaStacion, String EliminarStacion, String editar) {
        this.nuevaStacion = nuevaStacion;
        this.EliminarStacion = EliminarStacion;
        this.editar = editar;
    }

    public String getNuevaStacion() {
        return nuevaStacion;
    }

    public void setNuevaStacion(String nuevaStacion) {
        this.nuevaStacion = nuevaStacion;
    }

    public String getEliminarStacion() {
        return EliminarStacion;
    }

    public void setEliminarStacion(String EliminarStacion) {
        this.EliminarStacion = EliminarStacion;
    }

    public String getEditar() {
        return editar;
    }

    public void setEditar(String editar) {
        this.editar = editar;
    }

}
