package model.estacionamiento;

import java.util.ArrayList;

public class EstacionamientoContratado extends Estacionamiento{

    private ArrayList <Contacto> listaContactos;
    private String archivo_contrato;

    public EstacionamientoContratado(Integer id, String nombre, String ubicacion, Boolean activo,
            String archivoImagen) {
        super(id, nombre, ubicacion, activo, archivoImagen);
    }

    public EstacionamientoContratado(Integer id, String nombre, String ubicacion, Boolean activo,
            String archivoImagen,String archivo_contrato) {
        super(id, nombre, ubicacion, activo, archivoImagen);
        this.archivo_contrato = archivo_contrato;
    }

    public EstacionamientoContratado(Integer id, String nombre, String ubicacion, Boolean activo,
            String archivoImagen,ArrayList <Contacto> listaContactos,String archivo_contrato) {
        super(id, nombre, ubicacion, activo, archivoImagen);
        this.archivo_contrato = archivo_contrato;
        this.listaContactos = listaContactos;
    }
    
    public EstacionamientoContratado(Integer id, String nombre, String ubicacion, Boolean activo,
            String archivoImagen, ArrayList <HorarioEstacionamiento> horario, ArrayList <Espacio> listaEspacios,
            ArrayList <Contacto> listaContactos,String archivo_contrato) {
        super(id, nombre, ubicacion, activo, archivoImagen,horario,listaEspacios);
        this.archivo_contrato = archivo_contrato;
        this.listaContactos = listaContactos;
    }

    public ArrayList <Contacto> getContactos(){
        return listaContactos;
    }

    public void setListaContactos (ArrayList <Contacto> listaContactos){
        this.listaContactos = listaContactos;
    }
    
    public String getarchivoContrato(){
        return archivo_contrato;
    }

    public void setarchivoContrato (String archivoContrato){
        this.archivo_contrato = archivoContrato;
    }

}
