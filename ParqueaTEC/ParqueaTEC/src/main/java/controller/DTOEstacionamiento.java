
package controller;

import java.util.ArrayList;
import java.util.List;

import model.estacionamiento.Espacio;
import model.estacionamiento.Estacionamiento;
import model.estacionamiento.HorarioEstacionamiento;

/**
 *
 * @author JacobPG
 */
public class DTOEstacionamiento {
    
    private Integer id;
    private String nombre;
    private String ubicacion;
    private Boolean activo;
    private String archivoImagen;

    private ArrayList <HorarioEstacionamiento> horario = new ArrayList<>();
    private ArrayList <Espacio> listaEspacios = new ArrayList<>();

    private List<Estacionamiento> estacionamientos;

    public DTOEstacionamiento() {
    }

    public DTOEstacionamiento(Integer id, String nombre, String ubicacion, Boolean activo, String archivoImagen) {
        this.id = id;
        this.nombre = nombre;
        this.ubicacion = ubicacion;
        this.activo = activo;
        this.archivoImagen = archivoImagen;
    }

    public DTOEstacionamiento(Integer id, String nombre, String ubicacion, Boolean activo, String archivoImagen,ArrayList <HorarioEstacionamiento> horario,ArrayList <Espacio> listaEspacios) {
        this.id = id;
        this.nombre = nombre;
        this.ubicacion = ubicacion;
        this.activo = activo;
        this.archivoImagen = archivoImagen;
        this.horario = horario;
        this.listaEspacios = listaEspacios;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    public Boolean getActivo() {
        return activo;
    }

    public void setActivo(Boolean activo) {
        this.activo = activo;
    }
    
    public String getArchivoImagen() {
        return archivoImagen;
    }

    public void setArchivoImagen(String archivoImagen) {
        this.archivoImagen = archivoImagen;
    }

    public ArrayList<HorarioEstacionamiento> getHorario() {
        return horario;
    }

    public void setHorario(ArrayList<HorarioEstacionamiento> horario) {
        this.horario = horario;
    }

    public ArrayList<Espacio> getListaEspacios() {
        return listaEspacios;
    }

    public void setListaEspacios(ArrayList<Espacio> listaEspacios) {
        this.listaEspacios = listaEspacios;
    }

    public List<Estacionamiento> getEstacionamientos(){
        return estacionamientos;
    }

    public void setEstacionamientos(List<Estacionamiento> estacionamientos){
        this.estacionamientos = estacionamientos;
    }

}
