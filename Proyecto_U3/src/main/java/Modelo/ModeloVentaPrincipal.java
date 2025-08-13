package Modelo;

public class ModeloVentaPrincipal {

    private String buscarEstac, estacionOri, estacionDes;

    public ModeloVentaPrincipal(String buscarEstac, String estacionOri, String estacionDes) {
        this.buscarEstac = buscarEstac;
        this.estacionOri = estacionOri;
        this.estacionDes = estacionDes;
    }

    public String getBuscarEstac() {
        return buscarEstac;
    }

    public void setBuscarEstac(String buscarEstac) {
        this.buscarEstac = buscarEstac;
    }

    public String getEstacionOri() {
        return estacionOri;
    }

    public void setEstacionOri(String estacionOri) {
        this.estacionOri = estacionOri;
    }

    public String getEstacionDes() {
        return estacionDes;
    }

    public void setEstacionDes(String estacionDes) {
        this.estacionDes = estacionDes;
    }

}
