
package controller;

import java.sql.SQLException;
import java.util.ArrayList;

import controller.dao.DAODepartamentoImpl;
import model.TRol;
import model.Usuario;
import model.estacionamiento.Espacio;
import model.estacionamiento.Estacionamiento;
import model.estacionamiento.EstacionamientoContratado;
import model.estacionamiento.EstacionamientoPropio;
import model.funcionario.Departamento;
import model.funcionario.Funcionario;
import model.funcionario.Horario;
import model.funcionario.TFuncionario;

/**
 *
 * @author JacobPG
 */
public class MainController {
    
    private DTOEstacionamiento dtoEstacionamiento;
    private DTOFuncionario dtoFuncionario;
    private DTOEstacionamientoPropio dtoEstacionamientoPropio;
    private DTOEstacionamientoContratado dtoEstacionamientoContratado;
    private DTOUser dtoUser;
    private DTOFranjaHoraria dtoFranjaHoraria;
    
    private GestorEstacionamientos gEstacionamientos;
    private GestorFuncionarios gFuncionarios;
    
    
    private static MainController singletonControl;
    
    public static MainController getInstance(){
        if (singletonControl == null){
            singletonControl = new MainController();
        }
        return singletonControl;
    }
    
    private MainController() {
        dtoEstacionamiento = new DTOEstacionamiento();
        dtoEstacionamientoPropio = new DTOEstacionamientoPropio();
        dtoEstacionamientoContratado = new DTOEstacionamientoContratado();
        dtoFuncionario = new DTOFuncionario();
        dtoUser = new DTOUser();
        gEstacionamientos = new GestorEstacionamientos();
        gFuncionarios = new GestorFuncionarios();
    }

    public DTOEstacionamiento getDtoEstacionamiento() {
        return dtoEstacionamiento;
    }

    public DTOFuncionario getDtoFuncionario() {
        return dtoFuncionario;
    }

    public DTOUser getDtoUser() {
        return dtoUser;
    }
        
    public boolean agregarFuncionario(DTOFuncionario dtoFuncionario) throws SQLException{
        TFuncionario tipoFuncionario = TFuncionario.valueOf(dtoFuncionario.getTipoFuncionario().name());
        Departamento departamento = dtoFuncionario.getDepartamento();
        
        Funcionario funcionario = new Funcionario(dtoFuncionario.getCedula(),
                                            dtoFuncionario.getNombre(),
                                            dtoFuncionario.getApellido1(),
                                            dtoFuncionario.getApellido2(),
                                            dtoFuncionario.getDiscapacidad(),
                                            dtoFuncionario.getTelefono(),
                                            dtoFuncionario.getCorreoInstitucional(),
                                            dtoFuncionario.getCorreoAlterno(),
                                            dtoFuncionario.getActivo(),
                                            tipoFuncionario,
                                            departamento,
                                            dtoFuncionario.getHorario(),
                                            dtoFuncionario.getVehiculos());
                
        funcionario.setUsuario(new Usuario(funcionario.getCorreoInstitucional(), Usuario.generatePassword(), TRol.valueOf("FUNCIONARIO"), false));
        
        System.out.println(funcionario.getUsuario());
        
        return gFuncionarios.agregarFuncionario(funcionario);
    }

    public void getFuncionario(int cedula) throws SQLException{
        
        Funcionario funcionario = gFuncionarios.getFuncionario(cedula);
        if (funcionario != null){
            dtoFuncionario.setCedula(funcionario.getCedula());
            dtoFuncionario.setNombre(funcionario.getNombre());
            dtoFuncionario.setApellido1(funcionario.getApellido1());
            dtoFuncionario.setApellido2(funcionario.getApellido2());
            dtoFuncionario.setDiscapacidad(funcionario.getDiscapacidad());
            dtoFuncionario.setTelefono(funcionario.getTelefono());
            dtoFuncionario.setCorreoInstitucional(funcionario.getCorreoInstitucional());
            dtoFuncionario.setCorreoAlterno(funcionario.getCorreoAlterno());
            dtoFuncionario.setActivo(funcionario.getActivo());
            dtoFuncionario.setTipoFuncionario(funcionario.getTipoFuncionario());
            dtoFuncionario.setDepartamento(funcionario.getDepartamento());
        }
    }
     
    public boolean actualizarFuncionario(DTOFuncionario dtoFuncionario) throws SQLException{
        Funcionario funcionario = gFuncionarios.getFuncionario(dtoFuncionario.getCedula());
        if(funcionario != null){
            funcionario.setCorreoAlterno(dtoFuncionario.getCorreoAlterno());
            funcionario.setDepartamento(dtoFuncionario.getDepartamento());
            funcionario.setTelefono(dtoFuncionario.getTelefono());
            funcionario.setTipoFuncionario(dtoFuncionario.getTipoFuncionario());
            funcionario.setHorario(dtoFuncionario.getHorario());
            funcionario.setVehiculos(dtoFuncionario.getVehiculos());
            return gFuncionarios.actualizarFuncionario(funcionario);
        }
        return false;
    }

    public boolean eliminarFuncionario(int cedula) throws SQLException{
        return gFuncionarios.eliminarFuncionario(cedula);
    }

    public void getInformeFuncionarioOrdenados() throws SQLException{
        dtoFuncionario.setFuncionarios(gFuncionarios.getInformeFuncionarioOrdenados());
    }

    public void getInformeFuncionarioDepartamento(String codDepartamento) throws SQLException{
        dtoFuncionario.setFuncionarios(gFuncionarios.getInformeFuncionarioDepartamento(codDepartamento));
    }
    
    public void getInformeFranjas() throws SQLException{
        dtoFranjaHoraria.setFranjaHorarias(gFuncionarios.getInformeFranjas());
    }
    
    
    
    public void getUsuario(int cedula) throws SQLException{
        Usuario usuario = gFuncionarios.getUsuario(cedula);
        if (usuario != null){
            
            dtoUser.setUsername(usuario.getUsername());
            dtoUser.setPassword(usuario.getPassword());
            dtoUser.setRol(usuario.getRol());
            dtoUser.setNotificarAlterno(usuario.getNotificarAlterno());
        }
    }
     
    public boolean actualizarUsuario(DTOFuncionario dtoFuncionario) throws SQLException{
        Funcionario funcionario = gFuncionarios.getFuncionario(dtoFuncionario.getCedula());
        Usuario usuario = funcionario.getUsuario();
        
        if(funcionario != null){

            
            usuario.setUsername(dtoUser.getUsername());
            usuario.setPassword(dtoUser.getPassword());
            usuario.setRol(dtoUser.getRol());
            usuario.setNotificarAlterno(dtoUser.getNotificarAlterno());
            
            funcionario.setUsuario(usuario);
            
            return gFuncionarios.actualizarUsuario(funcionario);
        }
        return false;
    }

    public boolean eliminarUsuario(int cedula) throws SQLException{
        return gFuncionarios.eliminarUsuario(cedula);
    }
    
    public boolean login (DTOUser dtoUser) throws SQLException{
        
        Usuario usuario = new Usuario(dtoUser.getUsername(), dtoUser.getPassword(), null, null);
        
        return gFuncionarios.login(usuario);
    }
    
     

    public boolean activarMedioAlterno(int cedula) throws SQLException{
        return gFuncionarios.activarMedioAlterno(cedula);
    }
    

    public boolean agregarEstacionamientoPropio(DTOEstacionamientoPropio dtoEstacionamiento) throws SQLException{
        EstacionamientoPropio estacionamiento = new EstacionamientoPropio(dtoEstacionamiento.getId(), 
                                                            dtoEstacionamiento.getNombre(),
                                                            dtoEstacionamiento.getUbicacion(),
                                                            dtoEstacionamiento.getActivo(),
                                                            dtoEstacionamiento.getArchivoImagen(),
                                                            dtoEstacionamiento.getHorario(),
                                                            dtoEstacionamiento.getListaEspacios(),
                                                            dtoEstacionamiento.getImagen_Distribucion());
        return gEstacionamientos.agregarEstacionamientoPropio(estacionamiento);
    }

    public boolean agregarEstacionamientoContratado(DTOEstacionamientoContratado dtoEstacionamiento) throws SQLException{
        EstacionamientoContratado estacionamiento = new EstacionamientoContratado(dtoEstacionamiento.getId(), 
                                                            dtoEstacionamiento.getNombre(),
                                                            dtoEstacionamiento.getUbicacion(),
                                                            dtoEstacionamiento.getActivo(),
                                                            dtoEstacionamiento.getArchivoImagen(),
                                                            dtoEstacionamiento.getHorario(),
                                                            dtoEstacionamiento.getListaEspacios(),
                                                            dtoEstacionamiento.getlistaContactos(),
                                                            dtoEstacionamiento.getArchivoContrato());
        return gEstacionamientos.agregarEstacionamientoContratado(estacionamiento);
    }

    public void getEstacionamientoPropio(int id) throws SQLException{
        EstacionamientoPropio estacionamiento = gEstacionamientos.getEstacionamientoPropio(id);
        if (estacionamiento != null){
            dtoEstacionamientoPropio.setId(estacionamiento.getId());
            dtoEstacionamientoPropio.setNombre(estacionamiento.getNombre());
            dtoEstacionamientoPropio.setUbicacion(estacionamiento.getUbicacion());
            dtoEstacionamientoPropio.setArchivoImagen(estacionamiento.getArchivoImagen());
            dtoEstacionamientoPropio.setActivo(estacionamiento.getActivo());
            dtoEstacionamientoPropio.setHorario(estacionamiento.getHorario());
            dtoEstacionamientoPropio.setListaEspacios(estacionamiento.getListaEspacios());
            dtoEstacionamientoPropio.setImagen_distribucion(estacionamiento.getImagen_distribucion());
            
        }
    }

    public void getEstacionamientoContratado(int id) throws SQLException{
       EstacionamientoContratado estacionamiento = gEstacionamientos.getEstacionamientoContratado(id);
        if (estacionamiento != null){
            dtoEstacionamientoContratado.setId(estacionamiento.getId());
            dtoEstacionamientoContratado.setNombre(estacionamiento.getNombre());
            dtoEstacionamientoContratado.setUbicacion(estacionamiento.getUbicacion());
            dtoEstacionamientoContratado.setArchivoImagen(estacionamiento.getArchivoImagen());
            dtoEstacionamientoContratado.setActivo(estacionamiento.getActivo());
            dtoEstacionamientoContratado.setHorario(estacionamiento.getHorario());
            dtoEstacionamientoContratado.setListaEspacios(estacionamiento.getListaEspacios());
            dtoEstacionamientoContratado.setarchivoContrato(estacionamiento.getarchivoContrato());
            dtoEstacionamientoContratado.setlistaContactos(estacionamiento.getContactos());
        }
    }
     
    
    public boolean actualizarEstacionamientoPropio(DTOEstacionamientoPropio dtoEstacionamiento) throws SQLException{
        EstacionamientoPropio estacionamiento = gEstacionamientos.getEstacionamientoPropio(dtoEstacionamiento.getId());
        if (estacionamiento != null){
            estacionamiento.setId(dtoEstacionamientoPropio.getId());
            estacionamiento.setNombre(dtoEstacionamientoPropio.getNombre());
            estacionamiento.setUbicacion(dtoEstacionamientoPropio.getUbicacion());
            estacionamiento.setArchivoImagen(dtoEstacionamientoPropio.getArchivoImagen());
            estacionamiento.setActivo(dtoEstacionamientoPropio.getActivo());
            estacionamiento.setHorario(dtoEstacionamientoPropio.getHorario());
            estacionamiento.setListaEspacios(dtoEstacionamientoPropio.getListaEspacios());
            estacionamiento.setImagen_distribucion(dtoEstacionamientoPropio.getImagen_Distribucion());
            return gEstacionamientos.actualizarEstacionamientoPropio(estacionamiento);    
            
        }
        return false;
    }

    public boolean actualizarEstacionamientoContratado(DTOEstacionamientoContratado dtoEstacionamiento) throws SQLException{
        
        EstacionamientoContratado estacionamiento = gEstacionamientos.getEstacionamientoContratado(dtoEstacionamiento.getId());
        if (estacionamiento != null){
            estacionamiento.setId(dtoEstacionamientoPropio.getId());
            estacionamiento.setNombre(dtoEstacionamientoPropio.getNombre());
            estacionamiento.setUbicacion(dtoEstacionamientoPropio.getUbicacion());
            estacionamiento.setArchivoImagen(dtoEstacionamientoPropio.getArchivoImagen());
            estacionamiento.setActivo(dtoEstacionamientoPropio.getActivo());
            estacionamiento.setHorario(dtoEstacionamientoPropio.getHorario());
            estacionamiento.setListaEspacios(dtoEstacionamientoPropio.getListaEspacios());
            estacionamiento.setarchivoContrato(dtoEstacionamientoContratado.getArchivoContrato());
            estacionamiento.setListaContactos(dtoEstacionamientoContratado.getlistaContactos());

            
            return gEstacionamientos.actualizarEstacionamientoContratado(estacionamiento);    
            
        }
        return false;
    }
    

    public boolean eliminarEstacionamiento(int id) throws SQLException{
        return gEstacionamientos.eliminarEstacionamiento(id);
    }

    public void getInformeEstacionamientos() throws SQLException{
        dtoEstacionamiento.setEstacionamientos(gEstacionamientos.getInformeEstacionamientos());
    }
}
