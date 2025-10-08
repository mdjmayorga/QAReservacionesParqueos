package model.estacionamiento;

import java.util.ArrayList;

public class EstacionamientoPropio extends Estacionamiento {
    
    private String imagen_distribucion;

    public EstacionamientoPropio(Integer id, String nombre, String ubicacion, Boolean activo, String archivoImagen) {
        super(id, nombre, ubicacion, activo, archivoImagen);
    }

    public EstacionamientoPropio(Integer id, String nombre, String ubicacion, Boolean activo, String archivoImagen, String imagen_distribucion) {
        super(id, nombre, ubicacion, activo, archivoImagen);
        this.imagen_distribucion = imagen_distribucion;
    }

    public EstacionamientoPropio(Integer id, String nombre, String ubicacion, Boolean activo, String archivoImagen, ArrayList <HorarioEstacionamiento> horario, ArrayList <Espacio> listaEspacios, String imagen_distribucion) {
        super(id, nombre, ubicacion, activo, archivoImagen,horario,listaEspacios);
        this.imagen_distribucion = imagen_distribucion;
    }
    
    public String getImagen_distribucion() {
        return imagen_distribucion;
    }

    public void setImagen_distribucion(String imagenDistribucion){
        this.imagen_distribucion = imagenDistribucion;
    }
}
