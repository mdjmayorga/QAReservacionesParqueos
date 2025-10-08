
package controller.dao;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import model.funcionario.Funcionario;
import controller.dao.Conexion;
import java.util.logging.Level;
import java.util.logging.Logger;
import model.funcionario.FranjaHoraria;

/**
 *
 * @author JacobPG
 */
public class DAOFuncionarioImpl implements DAOTrasaccional{
    
    // instancia autorreferenciada para el uso de Singleton
    private static DAOFuncionarioImpl accesoFuncionarios;
    
    Conexion conector = Conexion.getInstance();

    private DAOFuncionarioImpl() {
    }        
    
    public static DAOFuncionarioImpl getInstance(){
        if (accesoFuncionarios == null)
            accesoFuncionarios = new DAOFuncionarioImpl();
        return accesoFuncionarios;
    }

    @Override
    public boolean create(Object obj){
        Funcionario nuevoFuncionario = (Funcionario)obj;
        try {
            
            if (conector.isFuncionario(nuevoFuncionario.getCedula()) != null)
                return false;
            
            conector.insertarFuncionario(nuevoFuncionario.getCedula(), nuevoFuncionario.getNombre(), nuevoFuncionario.getApellido1(), nuevoFuncionario.getApellido2(), nuevoFuncionario.getTelefono(), nuevoFuncionario.getCorreoAlterno(), nuevoFuncionario.getCorreoInstitucional(), nuevoFuncionario.getDiscapacidad(), nuevoFuncionario.getTipoFuncionario().ordinal(), nuevoFuncionario.getDepartamento().getCodigo(), nuevoFuncionario.getActivo());
            return true;
        } catch (SQLException ex) {
            Logger.getLogger(DAOFuncionarioImpl.class.getName()).log(Level.SEVERE, null, ex);
        }
        return true;
    }

    @Override
    public Object get(Object key) {
        int cedulaFuncionario = (int) key;
        try {
            
            return conector.getFuncionario(cedulaFuncionario);
        } catch (SQLException ex) {
            Logger.getLogger(DAOFuncionarioImpl.class.getName()).log(Level.SEVERE, null, ex);
        }
        return null;
    }

    @Override
    public List getAll() {
        try {
            return conector.getAllFuncionarios();
        } catch (SQLException ex) {
            Logger.getLogger(DAOFuncionarioImpl.class.getName()).log(Level.SEVERE, null, ex);
        }
        return null;
    }

    @Override
    public boolean update(Object obj) {
        Funcionario nuevoFuncionario = (Funcionario)obj;
        try {
            if (conector.isFuncionario(nuevoFuncionario.getCedula()) != null)
                conector.updateFuncionario(nuevoFuncionario.getCedula(), nuevoFuncionario.getNombre(), nuevoFuncionario.getApellido1(), nuevoFuncionario.getApellido2(), nuevoFuncionario.getTelefono(), nuevoFuncionario.getCorreoAlterno(), nuevoFuncionario.getCorreoInstitucional(), nuevoFuncionario.getDiscapacidad(), nuevoFuncionario.getTipoFuncionario().ordinal(), nuevoFuncionario.getDepartamento().getCodigo(), nuevoFuncionario.getActivo());
                return true;
            } catch (SQLException ex) {
            Logger.getLogger(DAOFuncionarioImpl.class.getName()).log(Level.SEVERE, null, ex);
        }
        return false;
    }
    
    @Override
    public boolean delete(Object key) {
        int cedulaFuncionario = (int) key;
        try {
            if (conector.isFuncionario(cedulaFuncionario) != null)
                return conector.deleteFuncionario(cedulaFuncionario);
        } catch (SQLException ex) {
            Logger.getLogger(DAOFuncionarioImpl.class.getName()).log(Level.SEVERE, null, ex);
        }
        return false;
    }
    
    public List<Funcionario> getInformeFuncionarioFuncionarioOrdenados(){
        try{
            return conector.getInformeFuncionarioOrdenados();
        }catch (SQLException ex) {
            Logger.getLogger(DAOFuncionarioImpl.class.getName()).log(Level.SEVERE, null, ex);
        }
        return null;
    }

    public List<Funcionario> getInformeFuncionarioFuncionarioDepartamento(Object key){
        String codDepartamento = (String) key;
        try{
            return conector.getInformeFuncionarioDepartamento(codDepartamento);
        }catch (SQLException ex) {
            Logger.getLogger(DAOFuncionarioImpl.class.getName()).log(Level.SEVERE, null, ex);
        }
        return null;
    }
    
    public List<FranjaHoraria> getInformeFrajas(){
        try{
            return conector.getInformeFranjas();
        }catch (SQLException ex) {
            Logger.getLogger(DAOFuncionarioImpl.class.getName()).log(Level.SEVERE, null, ex);
        }
        return null;
    }
    
    
}


