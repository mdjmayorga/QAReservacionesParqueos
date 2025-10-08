package controller;

import java.util.ArrayList;

import model.estacionamiento.Espacio;
import model.estacionamiento.HorarioEstacionamiento;

public class DTOEstacionamientoPropio extends DTOEstacionamiento {

    private String imagen_distribucion;

    public DTOEstacionamientoPropio() {
    }

    public DTOEstacionamientoPropio(Integer id, String nombre, String ubicacion, Boolean activo,
            String archivoImagen,String imagen_distribucion) {
        super(id, nombre, ubicacion, activo, archivoImagen);
        this.imagen_distribucion = imagen_distribucion;
    }

    public DTOEstacionamientoPropio(Integer id, String nombre, String ubicacion, Boolean activo,
            String archivoImagen, ArrayList <HorarioEstacionamiento> horario, ArrayList <Espacio> listaEspacios,
            String imagen_distribucion) {
        super(id, nombre, ubicacion, activo, archivoImagen,horario,listaEspacios);
        this.imagen_distribucion = imagen_distribucion;
    }

    public String getImagen_Distribucion(){
        return imagen_distribucion;
    }

    public void setImagen_distribucion(String Imagen_distribucion){
        this.imagen_distribucion = Imagen_distribucion;
    }

}
