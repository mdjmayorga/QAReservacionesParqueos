package controller;

import java.util.ArrayList;

import model.estacionamiento.Contacto;
import model.estacionamiento.Espacio;
import model.estacionamiento.HorarioEstacionamiento;

public class DTOEstacionamientoContratado extends DTOEstacionamiento{

    private ArrayList <Contacto> listaContactos;
    private String archivo_contrato;
    
    public DTOEstacionamientoContratado() {
    }

    public DTOEstacionamientoContratado(Integer id, String nombre, String ubicacion, Boolean activo,
            String archivoImagen,ArrayList <Contacto> listaContactos,String archivo_contrato) {
        super(id, nombre, ubicacion, activo, archivoImagen);
        this.archivo_contrato = archivo_contrato;
        this.listaContactos = listaContactos;
    }

    public DTOEstacionamientoContratado(Integer id, String nombre, String ubicacion, Boolean activo,
            String archivoImagen, ArrayList <HorarioEstacionamiento> horario, ArrayList <Espacio> listaEspacios,
            ArrayList <Contacto> listaContactos,String archivo_contrato) {
        super(id, nombre, ubicacion, activo, archivoImagen,horario,listaEspacios);
        this.archivo_contrato = archivo_contrato;
        this.listaContactos = listaContactos;
    }

    public String getArchivoContrato(){
        return archivo_contrato;
    }

    public void setarchivoContrato(String archivoContrato){
        this.archivo_contrato = archivoContrato;
    }

    public ArrayList <Contacto> getlistaContactos(){
        return listaContactos;
    }

    public void setlistaContactos(ArrayList <Contacto> listaContactos){
        this.listaContactos = listaContactos;
    }

}
