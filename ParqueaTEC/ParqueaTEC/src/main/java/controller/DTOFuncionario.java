
package controller;

import java.util.ArrayList;
import java.util.List;

import model.Usuario;
import model.funcionario.Departamento;
import model.funcionario.Funcionario;
import model.funcionario.Horario;
import model.funcionario.TFuncionario;

/**
 *
 * @author JacobPG
 */
public class DTOFuncionario {
    private int cedula;
    private String nombre;
    private String apellido1;
    private String apellido2;
    private Boolean discapacidad;
    private int telefono;
    private String correoInstitucional;
    private String correoAlterno;
    private Boolean activo;
    private TFuncionario tipoFuncionario;
    private Departamento departamento;

    private Usuario usuario;
    
    private ArrayList <Horario> horario = new ArrayList<>();
    private ArrayList <String> vehiculos = new ArrayList<>();

    private List<Funcionario> funcionarios;


    public DTOFuncionario(int cedula, String nombre, String apellido1, String apellido2, Boolean discapacidad, int telefono, String correoInstitucional, String correoAlterno, Boolean activo, TFuncionario tipoFuncionario, Departamento departamento, Usuario usuario, ArrayList <Horario> horario,ArrayList <String> vehiculos) {
        this.cedula = cedula;
        this.nombre = nombre;
        this.apellido1 = apellido1;
        this.apellido2 = apellido2;
        this.discapacidad = discapacidad;
        this.telefono = telefono;
        this.correoInstitucional = correoInstitucional;
        this.correoAlterno = correoAlterno;
        this.activo = activo;
        this.tipoFuncionario = tipoFuncionario;
        this.departamento = departamento;
        this.usuario= usuario;
        this.horario = horario;
        this.vehiculos = vehiculos;
    }

    
    public DTOFuncionario() {

    }

    public DTOFuncionario(int cedula, String nombre, String apellido1, String apellido2, Boolean discapacidad, int telefono, String correoInstitucional, String correoAlterno, Boolean activo, TFuncionario tipoFuncionario, Departamento departamento) {
        this.cedula = cedula;
        this.nombre = nombre;
        this.apellido1 = apellido1;
        this.apellido2 = apellido2;
        this.discapacidad = discapacidad;
        this.telefono = telefono;
        this.correoInstitucional = correoInstitucional;
        this.correoAlterno = correoAlterno;
        this.activo = activo;
        this.tipoFuncionario = tipoFuncionario;
        this.departamento = departamento;
    }


    public int getCedula() {
        return cedula;
    }

    public void setCedula(int i) {
        this.cedula = i;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido1() {
        return apellido1;
    }

    public void setApellido1(String apellido1) {
        this.apellido1 = apellido1;
    }

    public String getApellido2() {
        return apellido2;
    }

    public void setApellido2(String apellido2) {
        this.apellido2 = apellido2;
    }

    public Boolean getDiscapacidad() {
        return discapacidad;
    }

    public void setDiscapacidad(Boolean discapacidad) {
        this.discapacidad = discapacidad;
    }

    public int getTelefono() {
        return telefono;
    }

    public void setTelefono(int telefono) {
        this.telefono = telefono;
    }

    public String getCorreoInstitucional() {
        return correoInstitucional;
    }

    public void setCorreoInstitucional(String correoInstitucional) {
        this.correoInstitucional = correoInstitucional;
    }

    public String getCorreoAlterno() {
        return correoAlterno;
    }

    public void setCorreoAlterno(String correoAlterno) {
        this.correoAlterno = correoAlterno;
    }

    public Boolean getActivo() {
        return activo;
    }

    public void setActivo(Boolean activo) {
        this.activo = activo;
    }

    public TFuncionario getTipoFuncionario() {
        return tipoFuncionario;
    }

    public void setTipoFuncionario(TFuncionario tipoFuncionario) {
        this.tipoFuncionario = tipoFuncionario;
    }

    public Departamento getDepartamento() {
        return departamento;
    }

    public void setDepartamento(Departamento Departamento) {
        this.departamento = Departamento;
    }

    public ArrayList<Horario> getHorario() {
        return horario;
    }

    public void setHorario(ArrayList<Horario> horario) {
        this.horario = horario;
    }

    public ArrayList<String> getVehiculos() {
        return vehiculos;
    }

    public void setVehiculos(ArrayList<String> vehiculos) {
        this.vehiculos = vehiculos;
    }

    public List<Funcionario> getFuncionarios(){
        return funcionarios;
    }
    
    public void setFuncionarios(List<Funcionario> funcionarios){
        this.funcionarios = funcionarios;
    }

}
