package com.espe.proyecto_u3;

import Controlador.ControladorIniciarSesion;
import Modelo.ModeloIniciarSesion;
import Vista.Login;

public class Proyecto_U3 {

    public static void main(String[] args) {
        Login vista = new Login();
        ModeloIniciarSesion modelo = new ModeloIniciarSesion();
        ControladorIniciarSesion inicio = new ControladorIniciarSesion(vista, modelo);
        inicio.starView();
    }
}
